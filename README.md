# Supreme

Supreme is a Slimefun addon fork maintained by Allync for modern Paper and Folia servers.

This fork targets Minecraft 1.21.11, keeps Folia compatibility enabled, and packages the plugin as `Supreme-Folia-1.0.jar`.

## Fork Status

This repository is a maintained fork of the original Supreme project.

Goals of this fork:

- keep the addon usable on current Paper and Folia environments
- preserve the original progression, machines, gear, and resource systems
- ship practical fixes for production servers
- provide a clean build and release layout for deployment

## Compatibility

- Minecraft: Paper or Folia 1.21.11
- Java: 17+
- Required dependency: Slimefun

## Included Content

Supreme expands Slimefun with a large set of late-game content, including:

- new resources such as Aurum, Titanium, Adamantium, and Thornium
- generators, capacitors, and electric production chains
- gear, tools, weapons, and armor progression tiers
- magical resources, runes, and crafting systems
- utility machines such as Mob Collector, Virtual Aquarium, and Virtual Garden
- quarry machines with configurable outputs
- advanced tech progression through MobTech, Mutation, Robotics, and Tech Generator systems

## Build Output

The Maven build produces the deployment artifact below:

```text
target/Supreme-Folia-1.0.jar
```

## Building

```bash
mvn clean package
```

## Configuration

Main settings are available in `config.yml`. The most relevant options include:

- generator and quarry enablement
- production limits and custom tick delays
- machine timing values
- tech system toggles
- configurable quarry output tables
- power and equipment balancing

## License

This fork remains distributed under the GNU General Public License v3. See `LICENSE` for details.

## Credits

- Original Supreme project and contributors
- Fork maintenance, Folia support, and compatibility fixes by Allync
