package wl;

import com.fastretailing.data.product.entity.LimitedPurchaseDescriptionKind;
import com.uniqlo.sg.catalogue.R;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34462a;

    /* compiled from: ProductUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34463a;

        static {
            int[] iArr = new int[LimitedPurchaseDescriptionKind.values().length];
            try {
                iArr[LimitedPurchaseDescriptionKind.Product.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LimitedPurchaseDescriptionKind.Color.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LimitedPurchaseDescriptionKind.ProductColor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34463a = iArr;
        }
    }

    public f0(e0 e0Var) {
        this.f34462a = e0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r4 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        if (r4 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        if (r4 == null) goto L32;
     */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        an.s1 s1Var;
        String str;
        List<xl.y0> list;
        int i10;
        String str2;
        xl.y product = (xl.y) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        e0 e0Var = this.f34462a;
        if (e0Var.f34417v.x() == an.l.V2 && (list = product.f36184m) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                xl.q qVar = ((xl.y0) it.next()).f36214p;
                if (qVar != null) {
                    LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind = qVar.f36042c;
                    if (limitedPurchaseDescriptionKind == null) {
                        i10 = -1;
                    } else {
                        i10 = a.f34463a[limitedPurchaseDescriptionKind.ordinal()];
                    }
                    if (i10 != -1) {
                        gk.t tVar = e0Var.f34418w;
                        List<String> list2 = qVar.f36043d;
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 == 3) {
                                    str2 = tVar.a(R.string.text_purchase_quantity_limit_product_color, list2.get(0), list2.get(1));
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                str2 = tVar.a(R.string.text_purchase_quantity_limit_color, list2.get(0));
                            }
                        } else {
                            str2 = tVar.a(R.string.text_purchase_quantity_limit_product, list2.get(0));
                        }
                    }
                    str2 = "";
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    qVar.f36041b = str2;
                }
            }
        }
        String g4 = e0Var.f34415s.g();
        an.s1.Companion.getClass();
        s1Var = an.s1.DEFAULT;
        String b9 = e0Var.f34419x.b(s1Var.getCode());
        String language = Locale.getDefault().getLanguage();
        xl.o0 o0Var = product.J;
        if (o0Var != null) {
            str = o0Var.f36015a;
        } else {
            str = null;
        }
        if (o0Var != null) {
            String str3 = g4 + b9 + "/" + language + "/feature/multi-buy/" + str;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            o0Var.f36016b = str3;
        }
        return product;
    }
}
