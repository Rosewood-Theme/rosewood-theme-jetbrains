plugins {
	id("java")
	id("org.jetbrains.intellij.platform")
}

group = "com.rosewoodtheme"

version = "0.1.1"

dependencies {
	intellijPlatform {
		intellijIdeaCommunity("2024.2")
	}
}

intellijPlatform {
	pluginConfiguration {
		name = "Rosewood Theme"
	}
}

// Dev tooling / generator — not needed by the installed plugin.
tasks.processResources {
	exclude("theme/_pinecone-*")
}
