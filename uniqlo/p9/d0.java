package p9;

import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CardOptionsAdapter.kt */
/* loaded from: classes.dex */
public final class d0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ d0[] $VALUES;
    public static final d0 ADD;

    @NotNull
    public static final a Companion;
    public static final d0 DEFAULT;
    public static final d0 NORMAL;

    @NotNull
    private List<Integer> images;

    @NotNull
    private List<Integer> titles;

    /* compiled from: CardOptionsAdapter.kt */
    /* loaded from: classes.dex */
    public static final class a {
    }

    /* compiled from: CardOptionsAdapter.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27239a;

        static {
            int[] iArr = new int[n9.c.values().length];
            try {
                iArr[n9.c.CREDIT_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n9.c.BANK_ACCOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f27239a = iArr;
        }
    }

    private static final /* synthetic */ d0[] $values() {
        return new d0[]{DEFAULT, NORMAL, ADD};
    }

    static {
        Integer valueOf = Integer.valueOf(R.string.text_uqpay_remove_payment_method);
        List e10 = zr.p.e(Integer.valueOf(R.string.text_uqpay_pause_uqpay), valueOf);
        Integer valueOf2 = Integer.valueOf(R.drawable.lib_payment_ic_common_delete);
        DEFAULT = new d0("DEFAULT", 0, e10, zr.p.e(Integer.valueOf(R.drawable.lib_payment_ic_common_attention), valueOf2));
        List e11 = zr.p.e(Integer.valueOf(R.string.text_uqpay_set_payment_method), valueOf);
        Integer valueOf3 = Integer.valueOf(R.drawable.lib_payment_ic_common_creditcard);
        NORMAL = new d0("NORMAL", 1, e11, zr.p.e(valueOf3, valueOf2));
        ADD = new d0("ADD", 2, zr.p.e(Integer.valueOf(R.string.text_uqpay_regist_bankpay), Integer.valueOf(R.string.text_uqpay_register_d_pay), Integer.valueOf(R.string.text_uqpay_regist_credit_card)), zr.p.e(Integer.valueOf(R.drawable.lib_payment_ic_common_bank), Integer.valueOf(R.drawable.lib_payment_ic_dpay_24), valueOf3));
        d0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private d0(String str, int i10, List list, List list2) {
        this.titles = list;
        this.images = list2;
    }

    @NotNull
    public static fs.a<d0> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getNormalImageRes(n9.a aVar) {
        int i10 = b.f27239a[aVar.f24299a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return R.drawable.lib_payment_ic_dpay_24;
            }
            return R.drawable.lib_payment_ic_common_bank;
        }
        return R.drawable.lib_payment_ic_common_creditcard;
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }

    @NotNull
    public final List<Integer> getImages() {
        return this.images;
    }

    @NotNull
    public final List<Integer> getTitles() {
        return this.titles;
    }

    public final void setImages(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.images = list;
    }

    public final void setTitles(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.titles = list;
    }
}
