package em;

import com.uniqlo.sg.catalogue.R;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import zr.o;
import zr.p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FilterSectionType.kt */
/* loaded from: classes2.dex */
public final class b {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    @NotNull
    private final List<c> filterTypes;
    private final int title;
    public static final b STORE = new b("STORE", 0, p.e(c.STORE, c.INVENTORY_CONDITION), R.string.text_search_filter_stock);
    public static final b SIZE = new b("SIZE", 1, o.b(c.SIZE), R.string.text_size);
    public static final b COLOR = new b("COLOR", 2, o.b(c.COLOR), R.string.text_color);
    public static final b TAXONOMY = new b("TAXONOMY", 3, p.e(c.GENDER, c.CATEGORY, c.SUBCATEGORY), R.string.text_search_filter_gender_and_category);
    public static final b PRICE = new b("PRICE", 4, o.b(c.PRICE), R.string.text_price);
    public static final b OTHER = new b("OTHER", 5, o.b(c.OTHER), R.string.text_deals);

    private static final /* synthetic */ b[] $values() {
        return new b[]{STORE, SIZE, COLOR, TAXONOMY, PRICE, OTHER};
    }

    static {
        b[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private b(String str, int i10, List list, int i11) {
        this.filterTypes = list;
        this.title = i11;
    }

    @NotNull
    public static fs.a<b> getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    @NotNull
    public final List<c> getFilterTypes() {
        return this.filterTypes;
    }

    public final int getTitle() {
        return this.title;
    }
}
