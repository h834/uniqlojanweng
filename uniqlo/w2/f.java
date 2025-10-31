package w2;

import androidx.media3.common.u;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import w2.h;
import xd.n0;
import xd.t;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements h.g.a, SuccessContinuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f33753a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33754b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33755c;

    public /* synthetic */ f(bh.b bVar, bh.c cVar) {
        this.f33754b = bVar;
        this.f33753a = true;
        this.f33755c = cVar;
    }

    @Override // w2.h.g.a
    public final n0 a(int i10, u uVar, int[] iArr) {
        h hVar = (h) this.f33754b;
        h.c cVar = (h.c) this.f33755c;
        boolean z10 = this.f33753a;
        hVar.getClass();
        g gVar = new g(hVar);
        t.b bVar = t.f35504b;
        t.a aVar = new t.a();
        for (int i11 = 0; i11 < uVar.f4240a; i11++) {
            aVar.b(new h.a(i10, uVar, i11, cVar, iArr[i11], z10, gVar));
        }
        return aVar.e();
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        bh.b bVar = (bh.b) this.f33754b;
        boolean z10 = this.f33753a;
        bh.c cVar = (bh.c) this.f33755c;
        HashMap hashMap = bh.b.f6776d;
        if (z10) {
            synchronized (bVar) {
                bVar.f6780c = Tasks.forResult(cVar);
            }
        } else {
            bVar.getClass();
        }
        return Tasks.forResult(cVar);
    }

    public /* synthetic */ f(h hVar, h.c cVar, boolean z10) {
        this.f33754b = hVar;
        this.f33755c = cVar;
        this.f33753a = z10;
    }
}
