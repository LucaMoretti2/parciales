package parciales;

public class FileSaveStrategy implements AlmacenamientoStrategy {

	@Override
	public void guardar(String unaRuta, String unContenido) {
		// TODO Auto-generated method stub
		file.save(unaRuta, unContenido);
	}

}
