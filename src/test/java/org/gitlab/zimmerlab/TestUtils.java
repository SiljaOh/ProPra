package org.gitlab.zimmerlab;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;

import java.lang.reflect.Constructor;

public class TestUtils {

	public static ClassInfoList getClassesImplementingGameInterface() {
		try (ScanResult scanResult = new ClassGraph()
				.enableAllInfo().acceptPackages("org.gitlab.zimmerlab").scan()) {

			return scanResult.getClassesImplementing("org.gitlab.zimmerlab.Game");

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public static Class<?> getTicTacToeClass() {

		ClassInfoList widgetClasses = getClassesImplementingGameInterface();

		if (widgetClasses == null || widgetClasses.size() != 1) {
			return null;
		}

		try {
			return Class.forName(widgetClasses.get(0).getName());
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		return null;
	}

	public static Object getNewTicTacToeObject(int boardSize) {

		Class<?> iClass = getTicTacToeClass();

		try {

			Constructor<?> constr = iClass.getConstructor(int.class);

			return constr.newInstance(boardSize);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}
}
