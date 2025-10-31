package ka;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import ea.s;
import java.util.HashMap;
import java.util.Map;
import ma.a;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements a.InterfaceC0310a, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f20764a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20765b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20766c;

    public /* synthetic */ g(com.google.firebase.remoteconfig.internal.b bVar, long j10, HashMap hashMap) {
        this.f20765b = bVar;
        this.f20764a = j10;
        this.f20766c = hashMap;
    }

    @Override // ma.a.InterfaceC0310a
    public final Object execute() {
        h hVar = (h) this.f20765b;
        s sVar = (s) this.f20766c;
        hVar.f20769c.l(hVar.f20773g.a() + this.f20764a, sVar);
        return null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        com.google.firebase.remoteconfig.internal.b bVar = (com.google.firebase.remoteconfig.internal.b) this.f20765b;
        Map map = (Map) this.f20766c;
        int[] iArr = com.google.firebase.remoteconfig.internal.b.f10143j;
        return bVar.c(this.f20764a, task, map);
    }

    public /* synthetic */ g(h hVar, s sVar, long j10) {
        this.f20765b = hVar;
        this.f20766c = sVar;
        this.f20764a = j10;
    }
}
