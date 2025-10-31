package cl;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewWebLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c implements yq.j, dagger.android.a, lh.m, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public static final c f7500a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ c f7501b = new c();

    @Override // yq.j
    public Object apply(Object obj) {
        boolean z10;
        long longValue = ((Number) obj).longValue();
        if (longValue != 0) {
            Date date = new Date(longValue);
            int i10 = lj.j.f22521a;
            Intrinsics.checkNotNullParameter(date, "<this>");
            if (!new Date().after(new Date(date.getTime() + 7776000000L))) {
                z10 = false;
                return Boolean.valueOf(z10);
            }
        }
        z10 = true;
        return Boolean.valueOf(z10);
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return null;
    }

    @Override // lh.m
    public Object w() {
        return new lh.l();
    }
}
