package gp;

import android.view.View;
import androidx.annotation.NonNull;
import gp.h;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Item.java */
/* loaded from: classes2.dex */
public abstract class i<VH extends h> implements d {

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicLong f14966c = new AtomicLong(0);

    /* renamed from: a, reason: collision with root package name */
    public f f14967a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14968b;

    public i() {
        this(f14966c.decrementAndGet());
    }

    @Override // gp.d
    public final void d(@NonNull f fVar) {
        this.f14967a = fVar;
    }

    public abstract int e();

    @Override // gp.d
    public final int g(@NonNull i iVar) {
        if (this == iVar) {
            return 0;
        }
        return -1;
    }

    @Override // gp.d
    @NonNull
    public final i getItem(int i10) {
        if (i10 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException(androidx.activity.b.c("Wanted item at position ", i10, " but an Item is a Group of size 1"));
    }

    @Override // gp.d
    public final void h(@NonNull f fVar) {
        this.f14967a = null;
    }

    @Override // gp.d
    public final int i() {
        return 1;
    }

    public abstract void k(@NonNull h hVar);

    public void l(@NonNull h hVar, int i10) {
        k(hVar);
    }

    public void m(@NonNull h hVar, int i10, @NonNull List list, k kVar) {
        hVar.u = this;
        if (kVar != null) {
            hVar.f5531a.setOnClickListener(hVar.f14963w);
            hVar.f14962v = kVar;
        }
        l(hVar, i10);
    }

    @NonNull
    public VH n(@NonNull View view) {
        return (VH) new h(view);
    }

    public Object o(@NonNull i iVar) {
        return null;
    }

    public long p() {
        return this.f14968b;
    }

    public boolean r(@NonNull i iVar) {
        return equals(iVar);
    }

    public boolean s(@NonNull i iVar) {
        if (e() != iVar.e() || p() != iVar.p()) {
            return false;
        }
        return true;
    }

    public void v(@NonNull VH vh2) {
        if (vh2.f14962v != null) {
            vh2.u.getClass();
            vh2.f5531a.setOnClickListener(null);
        }
        vh2.u = null;
        vh2.f14962v = null;
    }

    public i(long j10) {
        new HashMap();
        this.f14968b = j10;
    }

    public int q(int i10) {
        return i10;
    }

    public void t(@NonNull VH vh2) {
    }

    public void u(@NonNull VH vh2) {
    }
}
