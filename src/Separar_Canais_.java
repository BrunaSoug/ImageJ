import ij.IJ;
import ij.ImagePlus;
import ij.plugin.PlugIn;
import ij.process.ByteProcessor;
import ij.process.ColorProcessor;

public class Separar_Canais_ implements PlugIn {

	public void run(String arg) {
		ImagePlus imagem = IJ.getImage();
		if (imagem == null) { 
			IJ.noImage(); 
			return; 
		}
		if (imagem.getType() != ImagePlus.COLOR_RGB) {
			IJ.error("Erro", "Precisa ser uma imagem colorida. :)");
			return;
		}
		int largura = imagem.getWidth();
		int altura = imagem.getHeight();
		ColorProcessor processadorCor = (ColorProcessor) imagem.getProcessor();
		ByteProcessor canalVermelho = new ByteProcessor(largura, altura);
		ByteProcessor canalVerde = new ByteProcessor(largura, altura);
		ByteProcessor canalAzul = new ByteProcessor(largura, altura);
		int[] pixelsDoVetor = new int[3]; 
		for (int y = 0; y < altura; y++) {
			for (int x = 0; x < largura; x++) {
				processadorCor.getPixel(x, y, pixelsDoVetor);
				canalVermelho.putPixel(x, y, pixelsDoVetor[0]);
				canalVerde.putPixel(x, y, pixelsDoVetor[1]);
				canalAzul.putPixel(x, y, pixelsDoVetor[2]);
			}
		}
		new ImagePlus("Canal Vermelho", canalVermelho).show();
		new ImagePlus("Canal Verde", canalVerde).show();
		new ImagePlus("Canal Azul", canalAzul).show();
	}
}