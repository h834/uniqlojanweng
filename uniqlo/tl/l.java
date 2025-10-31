package tl;

import an.o1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class l implements ui.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31754a;

    /* compiled from: StoreModeViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31755a;

        static {
            int[] iArr = new int[sh.a.values().length];
            try {
                iArr[sh.a.QR_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f31755a = iArr;
        }
    }

    public l(j jVar) {
        this.f31754a = jVar;
    }

    @Override // ui.a
    public final void a(@NotNull List<sh.m> resultPoints) {
        Intrinsics.checkNotNullParameter(resultPoints, "resultPoints");
    }

    @Override // ui.a
    public final void b(@NotNull ui.c result) {
        int i10;
        Intrinsics.checkNotNullParameter(result, "result");
        sh.k kVar = result.f32599a;
        String str = kVar.f30819a;
        sh.a aVar = kVar.f30822d;
        if (aVar == null) {
            i10 = -1;
        } else {
            i10 = a.f31755a[aVar.ordinal()];
        }
        j jVar = this.f31754a;
        if (i10 == 1) {
            if (jVar.f31743s.Y()) {
                Intrinsics.c(str);
                if (o0.h(str)) {
                    jVar.f31740p.e3(str);
                    return;
                }
            } else {
                vt.a.f33658a.g(a0.a.k("Invalid format scanned: ", str), new Object[0]);
            }
        } else {
            vt.a.f33658a.g(a0.a.k("Invalid format scanned: ", str), new Object[0]);
        }
        jVar.L.c(o1.f1589a);
    }
}
