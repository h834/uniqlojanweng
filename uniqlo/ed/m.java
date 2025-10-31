package ed;

import android.graphics.Canvas;
import android.graphics.Matrix;
import ed.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ShapePath.java */
/* loaded from: classes2.dex */
public final class m extends n.f {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f12864c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f12865d;

    public m(ArrayList arrayList, Matrix matrix) {
        this.f12864c = arrayList;
        this.f12865d = matrix;
    }

    @Override // ed.n.f
    public final void a(Matrix matrix, dd.a aVar, int i10, Canvas canvas) {
        Iterator it = this.f12864c.iterator();
        while (it.hasNext()) {
            ((n.f) it.next()).a(this.f12865d, aVar, i10, canvas);
        }
    }
}
