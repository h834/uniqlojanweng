package om;

import com.uniqlo.sg.catalogue.R;
import java.util.Calendar;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StoreDetailBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    @NotNull
    public static final C0347a Companion;
    public static final a FRI;
    public static final a HOL;
    public static final a MON;
    public static final a SAT;
    public static final a SUN;
    public static final a THU;
    public static final a TUE;
    public static final a WED;

    @NotNull
    private static final a today;
    private final int rawValue;
    private final int textRes;

    /* compiled from: StoreDetailBusinessModel.kt */
    /* renamed from: om.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0347a {
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{SUN, MON, TUE, WED, THU, FRI, SAT, HOL};
    }

    static {
        a aVar = new a("SUN", 0, 1, R.string.text_sunday_mid);
        SUN = aVar;
        a aVar2 = new a("MON", 1, 2, R.string.text_monday_mid);
        MON = aVar2;
        a aVar3 = new a("TUE", 2, 3, R.string.text_tuesday_mid);
        TUE = aVar3;
        a aVar4 = new a("WED", 3, 4, R.string.text_wednesday_mid);
        WED = aVar4;
        a aVar5 = new a("THU", 4, 5, R.string.text_thursday_mid);
        THU = aVar5;
        a aVar6 = new a("FRI", 5, 6, R.string.text_friday_mid);
        FRI = aVar6;
        a aVar7 = new a("SAT", 6, 7, R.string.text_saturday_mid);
        SAT = aVar7;
        a aVar8 = new a("HOL", 7, 8, R.string.text_holiday);
        HOL = aVar8;
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new C0347a();
        switch (Calendar.getInstance().get(7)) {
            case 1:
                break;
            case 2:
                aVar = aVar2;
                break;
            case 3:
                aVar = aVar3;
                break;
            case 4:
                aVar = aVar4;
                break;
            case 5:
                aVar = aVar5;
                break;
            case 6:
                aVar = aVar6;
                break;
            case 7:
                aVar = aVar7;
                break;
            default:
                aVar = aVar8;
                break;
        }
        today = aVar;
    }

    private a(String str, int i10, int i11, int i12) {
        this.rawValue = i11;
        this.textRes = i12;
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    public final int getTextRes() {
        return this.textRes;
    }
}
