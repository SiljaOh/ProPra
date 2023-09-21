package org.gitlab.zimmerlab;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;

import java.lang.reflect.Constructor;

public class TestUtils {

	public static Object getNewTicTacToeClass(int size) {

		try (ScanResult scanResult = new ClassGraph()
				.enableAllInfo().acceptPackages("org.gitlab.zimmerlab").scan()) {

			ClassInfoList widgetClasses = scanResult.getClassesImplementing("org.gitlab.zimmerlab.Game");

			if (widgetClasses.size() != 1) {
				return null;
			}

			Class<?> iClass = Class.forName(widgetClasses.get(0).getName());

			Constructor<?> constr = iClass.getConstructor(int.class);

			return constr.newInstance(size);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}
}
