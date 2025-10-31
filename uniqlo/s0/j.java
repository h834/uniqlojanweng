package s0;

import java.util.ArrayList;
import s0.k;

/* compiled from: FontRequestWorker.java */
/* loaded from: classes.dex */
public final class j implements u0.a<k.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f30252a;

    public j(String str) {
        this.f30252a = str;
    }

    @Override // u0.a
    public final void accept(k.a aVar) {
        k.a aVar2 = aVar;
        synchronized (k.f30255c) {
            w.h<String, ArrayList<u0.a<k.a>>> hVar = k.f30256d;
            ArrayList<u0.a<k.a>> orDefault = hVar.getOrDefault(this.f30252a, null);
            if (orDefault != null) {
                hVar.remove(this.f30252a);
                for (int i10 = 0; i10 < orDefault.size(); i10++) {
                    orDefault.get(i10).accept(aVar2);
                }
            }
        }
    }
}
