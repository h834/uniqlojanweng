package xn;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MessageTabList.kt */
/* loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    private final int deliverySegment;
    private final int title;
    public static final f WhatsNew = new f("WhatsNew", 0, R.string.text_app_news, 1);
    public static final f ForYou = new f("ForYou", 1, R.string.text_app_message, 2);
    public static final f OrderStatus = new f("OrderStatus", 2, R.string.text_app_orders, 3);

    private static final /* synthetic */ f[] $values() {
        return new f[]{WhatsNew, ForYou, OrderStatus};
    }

    static {
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private f(String str, int i10, int i11, int i12) {
        this.title = i11;
        this.deliverySegment = i12;
    }

    @NotNull
    public static fs.a<f> getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final int getDeliverySegment() {
        return this.deliverySegment;
    }

    public final int getTitle() {
        return this.title;
    }
}
