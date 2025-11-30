package parciales;

public class GoogleStrategy implements AlmacenamientoStrategy {

	@Override
	public void guardar(String unaRuta, String unContenido) {
		// TODO Auto-generated method stub
		GoogleDrive.upload(0, unaRuta, unContenido, 30);
	}

}
