package qa.selectron.firqua;

import java.util.List;

public record FilterResponse<T>(List<T> items, boolean hasTotals, Long total, Long pageCount) {
}
