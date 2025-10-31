package mi;

import com.google.zxing.NotFoundException;
import sh.m;

/* compiled from: BoundingBox.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final zh.b f23204a;

    /* renamed from: b, reason: collision with root package name */
    public final m f23205b;

    /* renamed from: c, reason: collision with root package name */
    public final m f23206c;

    /* renamed from: d, reason: collision with root package name */
    public final m f23207d;

    /* renamed from: e, reason: collision with root package name */
    public final m f23208e;

    /* renamed from: f, reason: collision with root package name */
    public final int f23209f;

    /* renamed from: g, reason: collision with root package name */
    public final int f23210g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final int f23211i;

    public c(zh.b bVar, m mVar, m mVar2, m mVar3, m mVar4) {
        boolean z10 = mVar == null || mVar2 == null;
        boolean z11 = mVar3 == null || mVar4 == null;
        if (z10 && z11) {
            throw NotFoundException.f10502c;
        }
        if (z10) {
            mVar = new m(0.0f, mVar3.f30825b);
            mVar2 = new m(0.0f, mVar4.f30825b);
        } else if (z11) {
            int i10 = bVar.f38384a;
            mVar3 = new m(i10 - 1, mVar.f30825b);
            mVar4 = new m(i10 - 1, mVar2.f30825b);
        }
        this.f23204a = bVar;
        this.f23205b = mVar;
        this.f23206c = mVar2;
        this.f23207d = mVar3;
        this.f23208e = mVar4;
        this.f23209f = (int) Math.min(mVar.f30824a, mVar2.f30824a);
        this.f23210g = (int) Math.max(mVar3.f30824a, mVar4.f30824a);
        this.h = (int) Math.min(mVar.f30825b, mVar3.f30825b);
        this.f23211i = (int) Math.max(mVar2.f30825b, mVar4.f30825b);
    }

    public c(c cVar) {
        this.f23204a = cVar.f23204a;
        this.f23205b = cVar.f23205b;
        this.f23206c = cVar.f23206c;
        this.f23207d = cVar.f23207d;
        this.f23208e = cVar.f23208e;
        this.f23209f = cVar.f23209f;
        this.f23210g = cVar.f23210g;
        this.h = cVar.h;
        this.f23211i = cVar.f23211i;
    }
}
