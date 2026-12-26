PROVIDES += "virtual/enigma2-mediaservice"
RPROVIDES:${PN} += "virtual-enigma2-mediaservice"
RCONFLICTS:${PN} += "enigma2-plugin-systemplugins-servicemp3"
RRECOMMENDS:${PN}:remove = "virtual-enigma2-mediaservice"
