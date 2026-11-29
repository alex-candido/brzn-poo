package br.com.brzn.dto;

import java.util.List;

/**
 * Capa de um local feita com o mapa real em volta dele (enquanto não há fotos): 6 tiles (3 colunas
 * x 2 linhas, 768x512px) e o deslocamento que coloca o ponto do local no centro da capa.
 */
public record MapCover(List<String> tiles, int offsetX, int offsetY) {
}
