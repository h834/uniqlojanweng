package f;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.k;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import f.g;
import java.util.HashMap;

/* compiled from: ActivityResultRegistry.java */
/* loaded from: classes.dex */
public final class d implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f13428b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g.a f13429c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f13430d;

    public d(g gVar, String str, b bVar, g.a aVar) {
        this.f13430d = gVar;
        this.f13427a = str;
        this.f13428b = bVar;
        this.f13429c = aVar;
    }

    @Override // androidx.lifecycle.p
    public final void f(@NonNull r rVar, @NonNull k.a aVar) {
        boolean equals = k.a.ON_START.equals(aVar);
        String str = this.f13427a;
        g gVar = this.f13430d;
        if (equals) {
            HashMap hashMap = gVar.f13441e;
            g.a aVar2 = this.f13429c;
            b bVar = this.f13428b;
            hashMap.put(str, new g.a(aVar2, bVar));
            HashMap hashMap2 = gVar.f13442f;
            if (hashMap2.containsKey(str)) {
                Object obj = hashMap2.get(str);
                hashMap2.remove(str);
                bVar.b(obj);
            }
            Bundle bundle = gVar.f13443g;
            a aVar3 = (a) bundle.getParcelable(str);
            if (aVar3 != null) {
                bundle.remove(str);
                bVar.b(aVar2.c(aVar3.f13426b, aVar3.f13425a));
                return;
            }
            return;
        }
        if (k.a.ON_STOP.equals(aVar)) {
            gVar.f13441e.remove(str);
        } else if (k.a.ON_DESTROY.equals(aVar)) {
            gVar.f(str);
        }
    }
}
