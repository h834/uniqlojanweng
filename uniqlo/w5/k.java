package w5;

import android.graphics.Matrix;
import android.graphics.Path;
import b6.h;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: MergePathsContent.java */
/* loaded from: classes.dex */
public final class k implements l, i {

    /* renamed from: a, reason: collision with root package name */
    public final Path f34006a = new Path();

    /* renamed from: b, reason: collision with root package name */
    public final Path f34007b = new Path();

    /* renamed from: c, reason: collision with root package name */
    public final Path f34008c = new Path();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f34009d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final b6.h f34010e;

    /* compiled from: MergePathsContent.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34011a;

        static {
            int[] iArr = new int[h.a.values().length];
            f34011a = iArr;
            try {
                iArr[h.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34011a[h.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34011a[h.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34011a[h.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34011a[h.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public k(b6.h hVar) {
        hVar.getClass();
        this.f34010e = hVar;
    }

    public final void a(Path.Op op2) {
        Matrix matrix;
        Matrix matrix2;
        Path path = this.f34007b;
        path.reset();
        Path path2 = this.f34006a;
        path2.reset();
        ArrayList arrayList = this.f34009d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            l lVar = (l) arrayList.get(size);
            if (lVar instanceof c) {
                c cVar = (c) lVar;
                ArrayList arrayList2 = (ArrayList) cVar.e();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path g4 = ((l) arrayList2.get(size2)).g();
                    x5.n nVar = cVar.f33962k;
                    if (nVar != null) {
                        matrix2 = nVar.d();
                    } else {
                        matrix2 = cVar.f33955c;
                        matrix2.reset();
                    }
                    g4.transform(matrix2);
                    path.addPath(g4);
                }
            } else {
                path.addPath(lVar.g());
            }
        }
        int i10 = 0;
        l lVar2 = (l) arrayList.get(0);
        if (lVar2 instanceof c) {
            c cVar2 = (c) lVar2;
            List<l> e10 = cVar2.e();
            while (true) {
                ArrayList arrayList3 = (ArrayList) e10;
                if (i10 >= arrayList3.size()) {
                    break;
                }
                Path g10 = ((l) arrayList3.get(i10)).g();
                x5.n nVar2 = cVar2.f33962k;
                if (nVar2 != null) {
                    matrix = nVar2.d();
                } else {
                    matrix = cVar2.f33955c;
                    matrix.reset();
                }
                g10.transform(matrix);
                path2.addPath(g10);
                i10++;
            }
        } else {
            path2.set(lVar2.g());
        }
        this.f34008c.op(path2, path, op2);
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f34009d;
            if (i10 < arrayList.size()) {
                ((l) arrayList.get(i10)).b(list, list2);
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // w5.i
    public final void e(ListIterator<b> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            b previous = listIterator.previous();
            if (previous instanceof l) {
                this.f34009d.add((l) previous);
                listIterator.remove();
            }
        }
    }

    @Override // w5.l
    public final Path g() {
        Path path = this.f34008c;
        path.reset();
        b6.h hVar = this.f34010e;
        if (hVar.f6610b) {
            return path;
        }
        int i10 = a.f34011a[hVar.f6609a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            a(Path.Op.XOR);
                        }
                    } else {
                        a(Path.Op.INTERSECT);
                    }
                } else {
                    a(Path.Op.REVERSE_DIFFERENCE);
                }
            } else {
                a(Path.Op.UNION);
            }
        } else {
            int i11 = 0;
            while (true) {
                ArrayList arrayList = this.f34009d;
                if (i11 >= arrayList.size()) {
                    break;
                }
                path.addPath(((l) arrayList.get(i11)).g());
                i11++;
            }
        }
        return path;
    }
}
