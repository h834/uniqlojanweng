package x5;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class k extends a<b6.l, Path> {

    /* renamed from: i, reason: collision with root package name */
    public final b6.l f35155i;

    /* renamed from: j, reason: collision with root package name */
    public final Path f35156j;

    public k(List<h6.a<b6.l>> list) {
        super(list);
        this.f35155i = new b6.l();
        this.f35156j = new Path();
    }

    @Override // x5.a
    public final Path g(h6.a<b6.l> aVar, float f10) {
        boolean z10;
        b6.l lVar = aVar.f15573b;
        b6.l lVar2 = aVar.f15574c;
        b6.l lVar3 = this.f35155i;
        if (lVar3.f6631b == null) {
            lVar3.f6631b = new PointF();
        }
        if (!lVar.f6632c && !lVar2.f6632c) {
            z10 = false;
        } else {
            z10 = true;
        }
        lVar3.f6632c = z10;
        ArrayList arrayList = lVar.f6630a;
        int size = arrayList.size();
        int size2 = lVar2.f6630a.size();
        ArrayList arrayList2 = lVar2.f6630a;
        if (size != size2) {
            g6.c.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int min = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = lVar3.f6630a;
        if (arrayList3.size() < min) {
            for (int size3 = arrayList3.size(); size3 < min; size3++) {
                arrayList3.add(new z5.a());
            }
        } else if (arrayList3.size() > min) {
            for (int size4 = arrayList3.size() - 1; size4 >= min; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = lVar.f6631b;
        PointF pointF2 = lVar2.f6631b;
        float f11 = pointF.x;
        float f12 = pointF2.x;
        PointF pointF3 = g6.f.f14641a;
        float a10 = androidx.activity.b.a(f12, f11, f10, f11);
        float f13 = pointF.y;
        float a11 = androidx.activity.b.a(pointF2.y, f13, f10, f13);
        if (lVar3.f6631b == null) {
            lVar3.f6631b = new PointF();
        }
        lVar3.f6631b.set(a10, a11);
        for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
            z5.a aVar2 = (z5.a) arrayList.get(size5);
            z5.a aVar3 = (z5.a) arrayList2.get(size5);
            PointF pointF4 = aVar2.f38045a;
            PointF pointF5 = aVar3.f38045a;
            z5.a aVar4 = (z5.a) arrayList3.get(size5);
            float f14 = pointF4.x;
            float a12 = androidx.activity.b.a(pointF5.x, f14, f10, f14);
            float f15 = pointF4.y;
            aVar4.f38045a.set(a12, androidx.activity.b.a(pointF5.y, f15, f10, f15));
            z5.a aVar5 = (z5.a) arrayList3.get(size5);
            PointF pointF6 = aVar2.f38046b;
            float f16 = pointF6.x;
            PointF pointF7 = aVar3.f38046b;
            float a13 = androidx.activity.b.a(pointF7.x, f16, f10, f16);
            float f17 = pointF6.y;
            aVar5.f38046b.set(a13, androidx.activity.b.a(pointF7.y, f17, f10, f17));
            z5.a aVar6 = (z5.a) arrayList3.get(size5);
            PointF pointF8 = aVar2.f38047c;
            float f18 = pointF8.x;
            PointF pointF9 = aVar3.f38047c;
            float a14 = androidx.activity.b.a(pointF9.x, f18, f10, f18);
            float f19 = pointF8.y;
            aVar6.f38047c.set(a14, androidx.activity.b.a(pointF9.y, f19, f10, f19));
        }
        Path path = this.f35156j;
        path.reset();
        PointF pointF10 = lVar3.f6631b;
        path.moveTo(pointF10.x, pointF10.y);
        PointF pointF11 = g6.f.f14641a;
        pointF11.set(pointF10.x, pointF10.y);
        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
            z5.a aVar7 = (z5.a) arrayList3.get(i10);
            PointF pointF12 = aVar7.f38045a;
            boolean equals = pointF12.equals(pointF11);
            PointF pointF13 = aVar7.f38046b;
            PointF pointF14 = aVar7.f38047c;
            if (equals && pointF13.equals(pointF14)) {
                path.lineTo(pointF14.x, pointF14.y);
            } else {
                path.cubicTo(pointF12.x, pointF12.y, pointF13.x, pointF13.y, pointF14.x, pointF14.y);
            }
            pointF11.set(pointF14.x, pointF14.y);
        }
        if (lVar3.f6632c) {
            path.close();
        }
        return path;
    }
}
