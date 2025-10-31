package a0;

import java.util.ArrayList;

/* compiled from: WidgetContainer.java */
/* loaded from: classes.dex */
public class o extends g {

    /* renamed from: s0, reason: collision with root package name */
    public ArrayList<g> f119s0 = new ArrayList<>();

    @Override // a0.g
    public void D() {
        this.f119s0.clear();
        super.D();
    }

    @Override // a0.g
    public final void G(y.c cVar) {
        super.G(cVar);
        int size = this.f119s0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f119s0.get(i10).G(cVar);
        }
    }

    public void R() {
        ArrayList<g> arrayList = this.f119s0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar = this.f119s0.get(i10);
            if (gVar instanceof o) {
                ((o) gVar).R();
            }
        }
    }
}
