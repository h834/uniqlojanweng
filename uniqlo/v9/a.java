package v9;

import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CardBrand.kt */
/* loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    @NotNull
    public static final C0477a Companion;

    @NotNull
    private final Integer[] digitGroup;

    @NotNull
    private final String displayName;
    private final int imageRes;

    @NotNull
    private final String regex;
    public static final a AMEX = new a("AMEX", 0, "American Express", "^(34[0-9]{4}|37[0-9]{4})", R.drawable.lib_payment_ic_membership_card_brand_amex, new Integer[]{4, 6, 5});
    public static final a VISA = new a("VISA", 1, "Visa", "^(4[0-9]{5})", R.drawable.lib_payment_ic_membership_card_brand_visa, new Integer[]{4, 4, 4, 4});
    public static final a MC = new a("MC", 2, "Master Card", "^(222[1-9][0-9]{2}|22[3-9][0-9]{3}|2[3-6][0-9]{4}|27[0-1][0-9]{3}|2720[0-9]{2}|5[1-5][0-9]{4})", R.drawable.lib_payment_ic_membership_card_brand_master, new Integer[]{4, 4, 4, 4});
    public static final a DINERS = new a("DINERS", 3, "Diners Club", "^(30[0-5][0-9]{3}|3095[0-9]{2}|36[0-9]{4}|3[8-9][0-9]{4})", R.drawable.lib_payment_ic_membership_card_brand_dinersclub, new Integer[]{4, 6, 4});
    public static final a JCB = new a("JCB", 4, "JCB", "^(352[8-9][0-9]{2}|35[3-8][0-9]{3})", R.drawable.lib_payment_ic_membership_card_brand_jcb, new Integer[]{4, 4, 4, 4});
    public static final a BANK = new a("BANK", 5, "銀行", "Unknown", R.drawable.lib_payment_ic_membership_card_bank, new Integer[]{4, 4, 4, 4});
    public static final a DPAY = new a("DPAY", 6, "DPAY", "Unknown", R.drawable.lib_payment_ic_dpay, new Integer[]{4, 4, 4, 4});
    public static final a UNKNOWN = new a("UNKNOWN", 7, "Unknown", "Unknown", 0, new Integer[]{4, 4, 4, 4});

    /* compiled from: CardBrand.kt */
    /* renamed from: v9.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0477a {
        @NotNull
        public static a a(@NotNull String number) {
            Intrinsics.checkNotNullParameter(number, "number");
            String replace = new Regex("\\s").replace(number, "");
            a[] values = a.values();
            ArrayList arrayList = new ArrayList();
            for (a aVar : values) {
                if (Pattern.compile(aVar.getRegex()).matcher(replace).find()) {
                    arrayList.add(aVar);
                }
            }
            if (arrayList.size() <= 1 && !arrayList.isEmpty()) {
                return (a) arrayList.get(0);
            }
            return a.UNKNOWN;
        }
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{AMEX, VISA, MC, DINERS, JCB, BANK, DPAY, UNKNOWN};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new C0477a();
    }

    private a(String str, int i10, String str2, String str3, int i11, Integer[] numArr) {
        this.displayName = str2;
        this.regex = str3;
        this.imageRes = i11;
        this.digitGroup = numArr;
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

    @NotNull
    public final Integer[] getDigitGroup() {
        return this.digitGroup;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getFormattedNumber(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        String replace = new Regex("\\s").replace(number, "");
        StringBuilder sb2 = new StringBuilder(replace);
        Integer[] numArr = this.digitGroup;
        int length = numArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = i11 + 1;
            i12 += numArr[i10].intValue();
            if (i12 < replace.length()) {
                sb2.insert(i11 + i12, " ");
                i10++;
                i11 = i13;
            } else {
                String sb3 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                return sb3;
            }
        }
        String sb4 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
        return sb4;
    }

    public final int getImageRes() {
        return this.imageRes;
    }

    public final int getNumberLength() {
        Integer[] numArr = this.digitGroup;
        Intrinsics.checkNotNullParameter(numArr, "<this>");
        int i10 = 0;
        for (Integer num : numArr) {
            i10 += num.intValue();
        }
        return (i10 + this.digitGroup.length) - 1;
    }

    @NotNull
    public final String getRegex() {
        return this.regex;
    }
}
