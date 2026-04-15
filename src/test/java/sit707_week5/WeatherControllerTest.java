package sit707_week5;

import org.junit.Assert;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class WeatherControllerTest {

	static WeatherController wController;
	static double[] hourlyTemperatures;
	static int nHours;

	@BeforeClass
	public static void setUp() {
		// Arrange
		wController = WeatherController.getInstance();
		nHours = wController.getTotalHours();
		hourlyTemperatures = new double[nHours];

		for (int i = 0; i < nHours; i++) {
			hourlyTemperatures[i] = wController.getTemperatureForHour(i + 1);
		}
	}

	@AfterClass
	public static void tearDown() {
		wController.close();
	}

	@Test
	public void testStudentIdentity() {
		String studentId = "S225389846";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Trilochan Adhikari";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testTemperatureMin() {
		System.out.println("+++ testTemperatureMin +++");

		// Arrange
		double minTemperature = 1000;

		// Act
		for (int i = 0; i < nHours; i++) {
			if (minTemperature > hourlyTemperatures[i]) {
				minTemperature = hourlyTemperatures[i];
			}
		}

		// Assert
		Assert.assertTrue(wController.getTemperatureMinFromCache() == minTemperature);
	}

	@Test
	public void testTemperatureMax() {
		System.out.println("+++ testTemperatureMax +++");

		// Arrange
		double maxTemperature = -1;

		// Act
		for (int i = 0; i < nHours; i++) {
			if (maxTemperature < hourlyTemperatures[i]) {
				maxTemperature = hourlyTemperatures[i];
			}
		}

		// Assert
		Assert.assertTrue(wController.getTemperatureMaxFromCache() == maxTemperature);
	}

	@Test
	public void testTemperatureAverage() {
		System.out.println("+++ testTemperatureAverage +++");

		// Arrange
		double sumTemp = 0;

		// Act
		for (int i = 0; i < nHours; i++) {
			sumTemp += hourlyTemperatures[i];
		}
		double averageTemp = sumTemp / nHours;

		// Assert
		Assert.assertTrue(wController.getTemperatureAverageFromCache() == averageTemp);
	}

	@Test
	public void testTemperaturePersist() {
		/*
		 * Remove below comments ONLY for 5.3C task.
		 */
//		System.out.println("+++ testTemperaturePersist +++");
//		
//		String persistTime = wController.persistTemperature(10, 19.5);
//		String now = new SimpleDateFormat("H:m:s").format(new Date());
//		System.out.println("Persist time: " + persistTime + ", now: " + now);
//		
//		Assert.assertTrue(persistTime.equals(now));
	}
}