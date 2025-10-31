package androidx.gridlayout.widget;

import androidx.gridlayout.widget.GridLayout;
import java.util.Arrays;

/* compiled from: GridLayout.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final GridLayout.i[] f3675a;

    /* renamed from: b, reason: collision with root package name */
    public int f3676b;

    /* renamed from: c, reason: collision with root package name */
    public final GridLayout.i[][] f3677c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f3678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GridLayout.k f3679e;

    public b(GridLayout.k kVar, GridLayout.i[] iVarArr) {
        this.f3679e = kVar;
        int length = iVarArr.length;
        this.f3675a = new GridLayout.i[length];
        this.f3676b = length - 1;
        int f10 = kVar.f() + 1;
        GridLayout.i[][] iVarArr2 = new GridLayout.i[f10];
        int[] iArr = new int[f10];
        for (GridLayout.i iVar : iVarArr) {
            int i10 = iVar.f3629a.f3659a;
            iArr[i10] = iArr[i10] + 1;
        }
        for (int i11 = 0; i11 < f10; i11++) {
            iVarArr2[i11] = new GridLayout.i[iArr[i11]];
        }
        Arrays.fill(iArr, 0);
        for (GridLayout.i iVar2 : iVarArr) {
            int i12 = iVar2.f3629a.f3659a;
            GridLayout.i[] iVarArr3 = iVarArr2[i12];
            int i13 = iArr[i12];
            iArr[i12] = i13 + 1;
            iVarArr3[i13] = iVar2;
        }
        this.f3677c = iVarArr2;
        this.f3678d = new int[this.f3679e.f() + 1];
    }

    public final void a(int i10) {
        int[] iArr = this.f3678d;
        if (iArr[i10] == 0) {
            iArr[i10] = 1;
            for (GridLayout.i iVar : this.f3677c[i10]) {
                a(iVar.f3629a.f3660b);
                int i11 = this.f3676b;
                this.f3676b = i11 - 1;
                this.f3675a[i11] = iVar;
            }
            iArr[i10] = 2;
        }
    }
}
