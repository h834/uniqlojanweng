package q4;

import android.os.Bundle;
import androidx.lifecycle.i;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p.b;
import q4.a;

/* compiled from: SavedStateRegistry.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public boolean f28093b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f28094c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f28095d;

    /* renamed from: e, reason: collision with root package name */
    public a.C0380a f28096e;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final p.b<String, b> f28092a = new p.b<>();

    /* renamed from: f, reason: collision with root package name */
    public boolean f28097f = true;

    /* compiled from: SavedStateRegistry.kt */
    /* loaded from: classes.dex */
    public interface a {
        void a(@NotNull e eVar);
    }

    /* compiled from: SavedStateRegistry.kt */
    /* loaded from: classes.dex */
    public interface b {
        @NotNull
        Bundle a();
    }

    public final Bundle a(@NotNull String key) {
        boolean z10;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f28095d) {
            Bundle bundle = this.f28094c;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(key);
            Bundle bundle3 = this.f28094c;
            if (bundle3 != null) {
                bundle3.remove(key);
            }
            Bundle bundle4 = this.f28094c;
            if (bundle4 != null && !bundle4.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                this.f28094c = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
    }

    public final b b() {
        String str;
        b bVar;
        Intrinsics.checkNotNullParameter("androidx.lifecycle.internal.SavedStateHandlesProvider", "key");
        Iterator<Map.Entry<String, b>> it = this.f28092a.iterator();
        do {
            b.e eVar = (b.e) it;
            if (eVar.hasNext()) {
                Map.Entry components = (Map.Entry) eVar.next();
                Intrinsics.checkNotNullExpressionValue(components, "components");
                str = (String) components.getKey();
                bVar = (b) components.getValue();
            } else {
                return null;
            }
        } while (!Intrinsics.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return bVar;
    }

    public final void c(@NotNull String key, @NotNull b provider) {
        boolean z10;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (this.f28092a.h(key, provider) == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
        } else {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void d() {
        Intrinsics.checkNotNullParameter(i.a.class, "clazz");
        if (this.f28097f) {
            a.C0380a c0380a = this.f28096e;
            if (c0380a == null) {
                c0380a = new a.C0380a(this);
            }
            this.f28096e = c0380a;
            try {
                i.a.class.getDeclaredConstructor(new Class[0]);
                a.C0380a c0380a2 = this.f28096e;
                if (c0380a2 != null) {
                    String className = i.a.class.getName();
                    Intrinsics.checkNotNullExpressionValue(className, "clazz.name");
                    Intrinsics.checkNotNullParameter(className, "className");
                    c0380a2.f28090a.add(className);
                    return;
                }
                return;
            } catch (NoSuchMethodException e10) {
                throw new IllegalArgumentException("Class " + i.a.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
    }
}
