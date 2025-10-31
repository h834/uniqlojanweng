package jj;

import androidx.lifecycle.r0;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewModelFactory.kt */
/* loaded from: classes2.dex */
public final class ke0 implements r0.b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<Class<? extends androidx.lifecycle.p0>, wr.a<androidx.lifecycle.p0>> f18937a;

    public ke0(@NotNull xd.o0 creators) {
        Intrinsics.checkNotNullParameter(creators, "creators");
        this.f18937a = creators;
    }

    @Override // androidx.lifecycle.r0.b
    @NotNull
    public final <T extends androidx.lifecycle.p0> T a(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Map<Class<? extends androidx.lifecycle.p0>, wr.a<androidx.lifecycle.p0>> map = this.f18937a;
        wr.a<androidx.lifecycle.p0> aVar = map.get(modelClass);
        if (aVar == null) {
            Iterator<Map.Entry<Class<? extends androidx.lifecycle.p0>, wr.a<androidx.lifecycle.p0>>> it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<? extends androidx.lifecycle.p0>, wr.a<androidx.lifecycle.p0>> next = it.next();
                Class<? extends androidx.lifecycle.p0> key = next.getKey();
                wr.a<androidx.lifecycle.p0> value = next.getValue();
                if (modelClass.isAssignableFrom(key)) {
                    aVar = value;
                    break;
                }
            }
        }
        if (aVar != null) {
            androidx.lifecycle.p0 p0Var = aVar.get();
            Intrinsics.d(p0Var, "null cannot be cast to non-null type T of com.uniqlo.ja.catalogue.di.ViewModelFactory.create");
            return (T) p0Var;
        }
        throw new IllegalArgumentException("unknown model class " + modelClass);
    }
}
