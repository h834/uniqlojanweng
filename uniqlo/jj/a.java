package jj;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppInjector.kt */
/* loaded from: classes2.dex */
public final class a extends ms.j implements Function2<androidx.fragment.app.h0, Fragment, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f18075a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Activity activity) {
        super(2);
        this.f18075a = activity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(androidx.fragment.app.h0 h0Var, Fragment fragment) {
        Fragment fragment2 = fragment;
        Intrinsics.checkNotNullParameter(h0Var, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        if ((fragment2 instanceof ie0) || (fragment2 instanceof j9.c)) {
            try {
                a7.g.K(fragment2);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException(this.f18075a.getClass() + " does not have injector for " + fragment2.getClass() + ". Did you forget to declare in Activity's Module?", e10);
            }
        }
        return Unit.f21786a;
    }
}
