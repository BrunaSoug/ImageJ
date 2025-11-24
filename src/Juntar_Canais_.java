import ij.IJ;
import ij.ImagePlus;
import ij.WindowManager;
import ij.plugin.PlugIn;
import ij.process.ByteProcessor;
import ij.process.ColorProcessor;
import ij.gui.GenericDialog;

public class Juntar_Canais_ implements PlugIn {

	public void run(String arg) {
		if (WindowManager.getImageCount() < 3) {
			IJ.error("Erro", "Precisa de pelo menos 3 imagens abertas");
			return;
		}
		int[] idsDasJanelas = WindowManager.getIDList();
		String[] titulosDasJanelas = new String[idsDasJanelas.length];
		for (int i = 0; i < idsDasJanelas.length; i++) {
			titulosDasJanelas[i] = WindowManager.getImage(idsDasJanelas[i]).getTitle();
		}
		GenericDialog caixaDeDialogo = new GenericDialog("Juntar Canais RGB");
		caixaDeDialogo.addChoice("Escolha a imagem do VERMELHO:", titulosDasJanelas, titulosDasJanelas[0]);
		caixaDeDialogo.addChoice("Escolha a imagem do VERDE:", titulosDasJanelas, titulosDasJanelas[1]);
		caixaDeDialogo.addChoice("Escolha a imagem do AZUL:", titulosDasJanelas, titulosDasJanelas[2]);
		caixaDeDialogo.showDialog();
		if (caixaDeDialogo.wasCanceled()) {
			return;}
		ImagePlus imagemVermelha = WindowManager.getImage(idsDasJanelas[caixaDeDialogo.getNextChoiceIndex()]);
		ImagePlus imagemVerde    = WindowManager.getImage(idsDasJanelas[caixaDeDialogo.getNextChoiceIndex()]);
		ImagePlus imagemAzul     = WindowManager.getImage(idsDasJanelas[caixaDeDialogo.getNextChoiceIndex()]);
		int largura = imagemVermelha.getWidth();
		int altura  = imagemVermelha.getHeight();
		if (imagemVerde.getWidth() != largura || imagemAzul.getWidth() != largura || imagemVerde.getHeight() != altura) {
			IJ.error("Erro", "As imagens precisam ter exatamente o mesmo tamanho");
			return;}
		ByteProcessor processadorVermelho = (ByteProcessor) imagemVermelha.getProcessor();
		ByteProcessor processadorVerde    = (ByteProcessor) imagemVerde.getProcessor();
		ByteProcessor processadorAzul     = (ByteProcessor) imagemAzul.getProcessor();
		ColorProcessor processadorSaida = new ColorProcessor(largura, altura);
		int[] vetorDeCores = new int[3];
		for (int y = 0; y < altura; y++) {
			for (int x = 0; x < largura; x++) {
				int valorR = processadorVermelho.getPixel(x, y);
				int valorG = processadorVerde.getPixel(x, y);
				int valorB = processadorAzul.getPixel(x, y);
				vetorDeCores[0] = valorR;
				vetorDeCores[1] = valorG;
				vetorDeCores[2] = valorB;
				processadorSaida.putPixel(x, y, vetorDeCores);
			}
		}
		new ImagePlus("Imagem RGB dos 3 canais", processadorSaida).show();
	}
}