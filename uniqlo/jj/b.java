package jj;

import androidx.fragment.app.Fragment;
import com.uniqlo.ja.catalogue.App;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppInjector.kt */
/* loaded from: classes2.dex */
public final class b extends ms.j implements Function2<androidx.fragment.app.h0, Fragment, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ App f18149a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(App app) {
        super(2);
        this.f18149a = app;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(androidx.fragment.app.h0 h0Var, Fragment fragment) {
        Fragment fragment2 = fragment;
        Intrinsics.checkNotNullParameter(h0Var, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        boolean z10 = fragment2 instanceof je0;
        App app = this.f18149a;
        if ((z10 && ((je0) fragment2).e()) || (fragment2 instanceof j9.d)) {
            app.d().c(fragment2);
        }
        if (fragment2 instanceof r7.b) {
            hj.d dVar = app.f10626p;
            if (dVar != null) {
                dVar.b((r7.b) fragment2);
            } else {
                Intrinsics.k("certonaDataCollectionManager");
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
