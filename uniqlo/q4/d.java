package q4;

import android.os.Bundle;
import androidx.lifecycle.k;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p.b;
import q4.c;

/* compiled from: SavedStateRegistryController.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f28098a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f28099b = new c();

    /* renamed from: c, reason: collision with root package name */
    public boolean f28100c;

    public d(e eVar) {
        this.f28098a = eVar;
    }

    public final void a() {
        boolean z10;
        e eVar = this.f28098a;
        k lifecycle = eVar.getLifecycle();
        if (lifecycle.b() == k.b.INITIALIZED) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            lifecycle.a(new a(eVar));
            final c cVar = this.f28099b;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            if (!cVar.f28093b) {
                lifecycle.a(new p() { // from class: q4.b
                    @Override // androidx.lifecycle.p
                    public final void f(r rVar, k.a event) {
                        c this$0 = c.this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(rVar, "<anonymous parameter 0>");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == k.a.ON_START) {
                            this$0.f28097f = true;
                        } else if (event == k.a.ON_STOP) {
                            this$0.f28097f = false;
                        }
                    }
                });
                cVar.f28093b = true;
                this.f28100c = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        if (!this.f28100c) {
            a();
        }
        k lifecycle = this.f28098a.getLifecycle();
        if (!lifecycle.b().isAtLeast(k.b.STARTED)) {
            c cVar = this.f28099b;
            if (cVar.f28093b) {
                if (!cVar.f28095d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    cVar.f28094c = bundle2;
                    cVar.f28095d = true;
                    return;
                }
                throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
            }
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void c(@NotNull Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        c cVar = this.f28099b;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        Bundle bundle = new Bundle();
        Bundle bundle2 = cVar.f28094c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        p.b<String, c.b> bVar = cVar.f28092a;
        bVar.getClass();
        b.d dVar = new b.d();
        bVar.f26940c.put(dVar, Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(dVar, "this.components.iteratorWithAdditions()");
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle.putBundle((String) entry.getKey(), ((c.b) entry.getValue()).a());
        }
        if (!bundle.isEmpty()) {
            outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
    }
}
