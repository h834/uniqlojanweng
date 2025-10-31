package l5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m5.i;
import ms.j;
import n5.l;
import org.jetbrains.annotations.NotNull;
import p5.s;
import zr.p;
import zr.z;

/* compiled from: WorkConstraintsTracker.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<m5.d<?>> f22182a;

    /* compiled from: WorkConstraintsTracker.kt */
    /* loaded from: classes.dex */
    public static final class a extends j implements Function1<m5.d<?>, CharSequence> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f22183a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(m5.d<?> dVar) {
            m5.d<?> it = dVar;
            Intrinsics.checkNotNullParameter(it, "it");
            String simpleName = it.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    public e(@NotNull l trackers) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        n5.f<c> fVar = trackers.f24099c;
        List<m5.d<?>> controllers = p.e(new m5.a(trackers.f24097a), new m5.b(trackers.f24098b), new i(trackers.f24100d), new m5.e(fVar), new m5.h(fVar), new m5.g(fVar), new m5.f(fVar));
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        this.f22182a = controllers;
    }

    public final boolean a(@NotNull s workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        List<m5.d<?>> list = this.f22182a;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            m5.d dVar = (m5.d) next;
            dVar.getClass();
            Intrinsics.checkNotNullParameter(workSpec, "workSpec");
            if (!dVar.b(workSpec) || !dVar.c(dVar.f23113a.a())) {
                z10 = false;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            g5.l.d().a(h.f22195a, "Work " + workSpec.f27069a + " constrained by " + z.z(arrayList, null, null, null, a.f22183a, 31));
        }
        return arrayList.isEmpty();
    }
}
