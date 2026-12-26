#!/usr/bin/env python3
"""Convert a Blockbench `.bbmodel` (java_block format) into a Minecraft Java block model JSON.

Usage:
    python tools/bbmodel_to_block_model.py <input.bbmodel> <output.json> [--namespace incubatormod]

Texture names are taken from the .bbmodel texture list and mapped to
`<namespace>:block/<file name without .png>`.
"""
import argparse
import json
import sys


def num(v):
    f = float(v)
    return int(f) if f.is_integer() else f


def convert(bb: dict, namespace: str) -> dict:
    textures = {}
    tex_map = {}
    particle = None
    for t in bb.get("textures", []):
        tid = str(t["id"])
        name = t["name"]
        if name.endswith(".png"):
            name = name[:-4]
        ref = f"{namespace}:block/{name}"
        tex_map[tid] = ref
        if t.get("particle") and particle is None:
            particle = ref
    # Keys must be strings ("0", "1", ...) and the "particle" entry picks the default texture.
    for tid, ref in tex_map.items():
        textures[tid] = ref

    elements = []
    for e in bb.get("elements", []):
        faces = {}
        for fname, face in e.get("faces", {}).items():
            raw = face.get("texture")
            if raw is None:
                continue
            tid = str(raw).lstrip("#")
            if tid in ("", "missing") or tid not in tex_map:
                continue
            faces[fname] = {
                "uv": [num(u) for u in face["uv"]],
                "texture": f"#{tid}",
            }
        if not faces:
            continue
        elements.append({
            "from": [num(v) for v in e["from"]],
            "to": [num(v) for v in e["to"]],
            "faces": faces,
        })

    out = {
        "parent": "minecraft:block/block",
        "render_type": "minecraft:cutout",
        "ambientocclusion": bool(bb.get("ambientocclusion", True)),
        "textures": {"particle": particle or next(iter(textures.values()))},
        "elements": elements,
    }
    out["textures"].update(textures)
    return out


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("input")
    ap.add_argument("output")
    ap.add_argument("--namespace", default="incubatormod")
    args = ap.parse_args()

    with open(args.input, "r", encoding="utf-8") as fh:
        bb = json.load(fh)
    if bb.get("meta", {}).get("model_format") not in (None, "java_block"):
        print("warning: model_format is not java_block", file=sys.stderr)

    model = convert(bb, args.namespace)
    with open(args.output, "w", encoding="utf-8", newline="\n") as fh:
        fh.write(dump_model(model))
    print(f"wrote {args.output}: {len(model['elements'])} elements, {len(model['textures']) - 1} textures")
    return 0


def j(value) -> str:
    return json.dumps(value, ensure_ascii=False)


def dump_model(model: dict) -> str:
    """Emit the compact layout Minecraft models usually use (one face per line)."""
    lines = ["{"]
    lines.append(f'  "parent": {j(model["parent"])},')
    lines.append(f'  "render_type": {j(model["render_type"])},')
    lines.append(f'  "ambientocclusion": {"true" if model["ambientocclusion"] else "false"},')
    lines.append('  "textures": {')
    items = list(model["textures"].items())
    for i, (k, v) in enumerate(items):
        lines.append(f'    {j(k)}: {j(v)}{"," if i < len(items) - 1 else ""}')
    lines.append("  },")
    lines.append('  "elements": [')
    for ei, el in enumerate(model["elements"]):
        lines.append("    {")
        lines.append(f'      "from": {j(el["from"])},')
        lines.append(f'      "to": {j(el["to"])},')
        lines.append('      "faces": {')
        faces = list(el["faces"].items())
        for fi, (fname, face) in enumerate(faces):
            lines.append(
                f'        {j(fname)}: {{ "uv": {j(face["uv"])}, "texture": {j(face["texture"])} }}'
                f'{"," if fi < len(faces) - 1 else ""}'
            )
        lines.append("      }")
        lines.append(f'    }}{"," if ei < len(model["elements"]) - 1 else ""}')
    lines.append("  ]")
    lines.append("}")
    return "\n".join(lines) + "\n"


if __name__ == "__main__":
    raise SystemExit(main())