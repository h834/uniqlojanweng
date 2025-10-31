package dj;

import aj.h;
import aj.h.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.fragment.app.v;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.d;

/* compiled from: FragmentBalloonLazy.kt */
/* loaded from: classes2.dex */
public final class a<T extends h.b> implements d<h>, Serializable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Fragment f11977a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final ts.b<T> f11978b;

    /* renamed from: c, reason: collision with root package name */
    public h f11979c;

    public a(@NotNull Fragment fragment, @NotNull ms.d factory) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.f11977a = fragment;
        this.f11978b = factory;
    }

    @Override // yr.d
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final h getValue() {
        a1 a1Var;
        h hVar = this.f11979c;
        if (hVar == null) {
            Fragment fragment = this.f11977a;
            if (fragment.u() != null) {
                ts.b<T> bVar = this.f11978b;
                Intrinsics.checkNotNullParameter(bVar, "<this>");
                Class<?> a10 = ((ms.c) bVar).a();
                Intrinsics.d(a10, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
                h.b bVar2 = (h.b) a10.newInstance();
                if (fragment.O != null) {
                    a1Var = fragment.A();
                } else {
                    a1Var = fragment;
                }
                Intrinsics.checkNotNullExpressionValue(a1Var, "if (fragment.view !== nu…     fragment\n          }");
                v f02 = fragment.f0();
                Intrinsics.checkNotNullExpressionValue(f02, "fragment.requireActivity()");
                h a11 = bVar2.a(f02, a1Var);
                this.f11979c = a11;
                return a11;
            }
            throw new IllegalArgumentException("Balloon can not be initialized. The passed fragment's context is null.");
        }
        return hVar;
    }

    @Override // yr.d
    public final boolean b() {
        if (this.f11979c != null) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String toString() {
        if (b()) {
            return getValue().toString();
        }
        return "Lazy value not initialized yet.";
    }
}
