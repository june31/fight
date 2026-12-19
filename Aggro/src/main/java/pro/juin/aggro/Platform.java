package pro.juin.aggro;

import java.util.List;
import java.util.function.Supplier;

import pro.juin.aggro.plugins.CodeChef;
import pro.juin.aggro.plugins.CodinGamePlayer;
import pro.juin.aggro.plugins.CodinGameSolution;
import pro.juin.aggro.plugins.Default;
import pro.juin.aggro.plugins.Isograd;

public abstract class Platform extends AggroCommon {

	/**
	 * All known plugins. To support a new competition site, create a Platform subclass
	 * in the plugins package and add it here.
	 */
	private static final List<Supplier<Platform>> PLUGINS = List.of(
			CodeChef::new,
			CodinGamePlayer::new,
			CodinGameSolution::new,
			Default::new,
			Isograd::new);

	/**
	 * Retrieve the platform compatible with the main class name.
	 *
	 * @param mainClassName the main class name, such as "CGS_Foo"
	 * @return the platform
	 */
	public static Platform detect(String mainClassName) {
		Platform platform = null;
		for (Supplier<Platform> supplier : PLUGINS) {
			Platform plugin = supplier.get();
			if (plugin.isCompatible(mainClassName)) {
				if (platform != null) {
					fail(mainClassName + " class is compatible with 2 plugins: " + platform.getName() + " and " + plugin.getName() + ".");
				}
				platform = plugin;
			}
		}
		if (platform == null) fail("No plugin is compatible with " + mainClassName + " class.");
		return platform;
	}

	/**
	 * Return true if a plugin is compatible with the main class name.
	 *
	 * @param mainClassName the main class name, such as "CGS_Foo"
	 * @return true if exactly one plugin is compatible
	 */
	public static boolean isSupported(String mainClassName) {
		return PLUGINS.stream().filter(s -> s.get().isCompatible(mainClassName)).count() == 1;
	}

	/**
	 * Return true if this plug-in is compatible with the main unit.
	 * 
	 * @param name the main unit name, such as "XX_YY.java"
	 * @return true if this plug-in is compatible
	 */
	private boolean isCompatible(String name) {
		int pos = name.indexOf('_');
		if (pos == -1) return false;
		return isLowerCasePrefixCompatible(name.substring(0, pos).toLowerCase());
	}
	
	/**
	 * Return the platform name.
	 * 
	 * @return the platform name 
	 */
	public abstract String getName();
	
	/**
	 * Return the target class name.
	 * 
	 * @return the target class name
	 */
	public abstract String getTargetClassName();

	/**
	 * Return the target package name. Null if no package (default)
	 * 
	 * @return the target package name
	 */
	public String getTargetPackageName() {
		return null;
	}

	/**
	 * Return true if this plug-in is compatible with the provided prefixes.
	 * 
	 * @param lowerCasePrefix the provided lower case prefix
	 * @return true if this plug-in is compatible
	 */
	protected abstract boolean isLowerCasePrefixCompatible(String lowerCasePrefix);

	/**
	 * Shall the result be stored in the clipboard (default = true)?
	 * 
	 * @return true if the result be stored in the clipboard
	 */
	public boolean clipboardMode() {
		return true;
	}
	
	/**
	 * Shall the scanner be replaced according to the rule in aggro.properties (default = true)?
	 * 
	 * @return true if the scanner shall be replaced
	 */
	public boolean scanReplaceMode() {
		return true;
	}
	
	/**
	 * Is the main class public? If not, it is package protected (default = true).
	 * 
	 * @return true if the main class is public
	 */
	public boolean isPublic() {
		return true;
	}
}
