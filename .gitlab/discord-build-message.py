import json
import sys

ROLE_ID = "1568644775983456276"


def main(mio_version, mc_version, download_url):
    content = f"# Mio V2-SBDEVnightly {mio_version} {mc_version}\n\n"
    content += "Official site: https://mioclient.me/\n"
    content += "Telegram: https://t.me/IMsbDEV\n"
    content += "Discord: dump3sb"

    footer = f"\n\n<@&{ROLE_ID}>"
    if download_url:
        footer = f"\n\n[Download the JAR on GitLab]({download_url})" + footer

    print(json.dumps({
        "content": content + footer,
        "allowed_mentions": {"roles": [ROLE_ID]},
        "flags": 4,
    }))


if __name__ == "__main__":
    main(*sys.argv[1:])
