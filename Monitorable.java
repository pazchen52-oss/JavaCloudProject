package cloudproject;

public interface Monitorable {
	String generateHealthReport();
	int getUptime();
}