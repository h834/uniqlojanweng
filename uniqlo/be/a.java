package be;

import a6.h;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: TypeVisitor.java */
/* loaded from: classes2.dex */
public abstract class a implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6726a;

    /* renamed from: b, reason: collision with root package name */
    public final Collection f6727b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Float f10) {
        this(Collections.singletonList(new h6.a(f10)));
        this.f6726a = 2;
    }

    public abstract void a();

    public abstract void c();

    public final void d(Object obj, boolean z10) {
        Set set = (Set) this.f6727b;
        int size = set.size();
        if (z10) {
            set.add(obj);
            if (size == 0) {
                a();
                return;
            }
            return;
        }
        if (set.remove(obj) && size == 1) {
            c();
        }
    }

    @Override // a6.h
    public final List i() {
        return (List) this.f6727b;
    }

    @Override // a6.h
    public final boolean k() {
        Collection collection = this.f6727b;
        if (((List) collection).isEmpty()) {
            return true;
        }
        if (((List) collection).size() == 1 && ((h6.a) ((List) collection).get(0)).c()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        switch (this.f6726a) {
            case 2:
                StringBuilder sb2 = new StringBuilder();
                List list = (List) this.f6727b;
                if (!list.isEmpty()) {
                    sb2.append("values=");
                    sb2.append(Arrays.toString(list.toArray()));
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public a(List list) {
        this.f6726a = 2;
        this.f6727b = list;
    }

    public a(int i10) {
        this.f6726a = i10;
        if (i10 != 1) {
            this.f6727b = new HashSet();
        } else {
            this.f6727b = Collections.newSetFromMap(new IdentityHashMap());
        }
    }
}
