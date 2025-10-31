package jh;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: JsonArray.java */
/* loaded from: classes2.dex */
public final class j extends m implements Iterable<m> {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<m> f18055a = new ArrayList<>();

    public final boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof j) || !((j) obj).f18055a.equals(this.f18055a))) {
            return false;
        }
        return true;
    }

    @Override // jh.m
    public final String h() {
        ArrayList<m> arrayList = this.f18055a;
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0).h();
        }
        throw new IllegalStateException(ag.x.f("Array must have size 1, but has size ", size));
    }

    public final int hashCode() {
        return this.f18055a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<m> iterator() {
        return this.f18055a.iterator();
    }
}
