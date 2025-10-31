package vm;

import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import xl.b1;
import xl.d1;
import xl.e1;
import zr.b0;
import zr.z;

/* compiled from: StylingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class r<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f33551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f33552b;

    /* compiled from: StylingListUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33553a;

        static {
            int[] iArr = new int[e1.values().length];
            try {
                iArr[e1.BOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e1.HINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33553a = iArr;
        }
    }

    public r(e1 e1Var, m mVar) {
        this.f33551a = e1Var;
        this.f33552b = mVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Collection collection;
        Collection collection2;
        b1 it = (b1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = a.f33553a[this.f33551a.ordinal()];
        m mVar = this.f33552b;
        if (i10 != 1) {
            if (i10 == 2) {
                mVar.f33540j = Integer.valueOf(it.f35836b.f35853d);
                d1 d1Var = mVar.f33539i;
                d1 d1Var2 = it.f35836b;
                Intrinsics.checkNotNullParameter(d1Var2, "new");
                if (d1Var == null || (collection2 = d1Var.f35852c) == null) {
                    collection2 = b0.f39229a;
                }
                return d1.a(d1Var2, z.q(z.D(d1Var2.f35852c, collection2)));
            }
            throw new NoWhenBranchMatchedException();
        }
        mVar.f33540j = Integer.valueOf(it.f35835a.f35853d);
        d1 d1Var3 = mVar.f33539i;
        d1 d1Var4 = it.f35835a;
        Intrinsics.checkNotNullParameter(d1Var4, "new");
        if (d1Var3 == null || (collection = d1Var3.f35852c) == null) {
            collection = b0.f39229a;
        }
        return d1.a(d1Var4, z.q(z.D(d1Var4.f35852c, collection)));
    }
}
