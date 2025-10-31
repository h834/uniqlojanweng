package ag;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import je.a;

/* compiled from: ProxyAnalyticsConnector.java */
/* loaded from: classes2.dex */
public final class l0 implements je.a {

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f917a;

    /* compiled from: ProxyAnalyticsConnector.java */
    /* loaded from: classes2.dex */
    public static class a implements a.InterfaceC0258a {

        /* renamed from: c, reason: collision with root package name */
        public static final Object f918c = new Object();

        /* renamed from: a, reason: collision with root package name */
        public HashSet f919a = new HashSet();

        /* renamed from: b, reason: collision with root package name */
        public volatile a.InterfaceC0258a f920b;

        public a(String str, a.b bVar, fg.a aVar) {
            aVar.a(new i2.q(3, this, str, bVar));
        }

        @Override // je.a.InterfaceC0258a
        public final void a(@NonNull Set<String> set) {
            a.InterfaceC0258a interfaceC0258a = this.f920b;
            if (interfaceC0258a == f918c) {
                return;
            }
            if (interfaceC0258a != null) {
                interfaceC0258a.a(set);
            } else {
                synchronized (this) {
                    this.f919a.addAll(set);
                }
            }
        }
    }

    public l0(fg.a<je.a> aVar) {
        this.f917a = aVar;
        aVar.a(new a1.d(this, 17));
    }

    @Override // je.a
    public final void a(@NonNull String str, @NonNull String str2) {
        je.a aVar;
        Object obj = this.f917a;
        if (obj instanceof je.a) {
            aVar = (je.a) obj;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }

    @Override // je.a
    @NonNull
    public final Map<String, Object> b(boolean z10) {
        return Collections.emptyMap();
    }

    @Override // je.a
    public final void c(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        je.a aVar;
        Object obj = this.f917a;
        if (obj instanceof je.a) {
            aVar = (je.a) obj;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.c(str, str2, bundle);
        }
    }

    @Override // je.a
    public final int d(@NonNull String str) {
        return 0;
    }

    @Override // je.a
    @NonNull
    public final a.InterfaceC0258a e(@NonNull String str, @NonNull a.b bVar) {
        Object obj = this.f917a;
        if (obj instanceof je.a) {
            return ((je.a) obj).e(str, bVar);
        }
        return new a(str, bVar, (fg.a) obj);
    }

    @Override // je.a
    @NonNull
    public final List h(@NonNull String str) {
        return Collections.emptyList();
    }

    @Override // je.a
    public final void f(@NonNull a.c cVar) {
    }

    @Override // je.a
    public final void g(@NonNull String str) {
    }
}
