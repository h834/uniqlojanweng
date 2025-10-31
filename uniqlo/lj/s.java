package lj;

import com.google.android.material.snackbar.Snackbar;
import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: FragmentExt.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gk.n f22538a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f22539b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Snackbar f22540c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(gk.n nVar, Function0<Unit> function0, Snackbar snackbar) {
        super(0);
        this.f22538a = nVar;
        this.f22539b = function0;
        this.f22540c = snackbar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        if (this.f22538a.h == o.a.OFFLINE) {
            this.f22539b.invoke();
            this.f22540c.b(3);
        }
        return Unit.f21786a;
    }
}
