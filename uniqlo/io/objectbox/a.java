package io.objectbox;

import com.fastretailing.data.product.entity.local.ProductCache;
import io.objectbox.exception.DbException;
import io.objectbox.query.QueryBuilder;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: Box.java */
/* loaded from: classes2.dex */
public final class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final BoxStore f17323a;

    /* renamed from: b, reason: collision with root package name */
    public final Class<T> f17324b;

    /* renamed from: c, reason: collision with root package name */
    public final ThreadLocal<Cursor<T>> f17325c = new ThreadLocal<>();

    /* renamed from: d, reason: collision with root package name */
    public final ThreadLocal<Cursor<T>> f17326d = new ThreadLocal<>();

    /* renamed from: e, reason: collision with root package name */
    public volatile Field f17327e;

    public a(BoxStore boxStore, Class<T> cls) {
        this.f17323a = boxStore;
        this.f17324b = cls;
        ((c) boxStore.f17305e.get(cls)).getIdGetter();
    }

    public final void a(ProductCache productCache) {
        if (this.f17327e == null) {
            try {
                this.f17327e = vp.e.f33629b.a(this.f17324b, "__boxStore");
            } catch (Exception e10) {
                throw new DbException("Entity cannot be attached - only active entities with relationships support attaching (class has no __boxStore field(?)) : " + this.f17324b, e10);
            }
        }
        try {
            this.f17327e.set(productCache, this.f17323a);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11);
        }
    }

    public final void b(Cursor<T> cursor) {
        if (this.f17325c.get() == null) {
            cursor.close();
            Transaction tx = cursor.getTx();
            tx.h();
            tx.close();
        }
    }

    public final Cursor<T> c() {
        Transaction transaction = this.f17323a.f17313v.get();
        if (transaction != null) {
            if (!transaction.f17322e) {
                Cursor<T> cursor = this.f17325c.get();
                if (cursor == null || cursor.getTx().f17322e) {
                    Cursor<T> C = transaction.C(this.f17324b);
                    this.f17325c.set(C);
                    return C;
                }
                return cursor;
            }
            throw new IllegalStateException("Active TX is closed");
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        Cursor<T> e10 = e();
        try {
            for (T first = e10.first(); first != null; first = e10.next()) {
                arrayList.add(first);
            }
            return arrayList;
        } finally {
            j(e10);
        }
    }

    public final Cursor<T> e() {
        Cursor<T> c10 = c();
        if (c10 != null) {
            return c10;
        }
        Cursor<T> cursor = this.f17326d.get();
        if (cursor != null) {
            Transaction transaction = cursor.tx;
            if (!transaction.f17322e) {
                transaction.a();
                if (transaction.nativeIsRecycled(transaction.f17318a)) {
                    transaction.a();
                    transaction.f17321d = transaction.f17319b.f17316y;
                    transaction.nativeRenew(transaction.f17318a);
                    cursor.renew();
                    return cursor;
                }
            }
            throw new IllegalStateException("Illegal reader TX state");
        }
        Cursor<T> C = this.f17323a.a().C(this.f17324b);
        this.f17326d.set(C);
        return C;
    }

    public final Cursor<T> f() {
        Cursor<T> c10 = c();
        if (c10 != null) {
            return c10;
        }
        Transaction h = this.f17323a.h();
        try {
            return h.C(this.f17324b);
        } catch (RuntimeException e10) {
            h.close();
            throw e10;
        }
    }

    public final long g(T t7) {
        Cursor<T> f10 = f();
        try {
            long put = f10.put(t7);
            b(f10);
            return put;
        } finally {
            k(f10);
        }
    }

    public final void h(Collection<T> collection) {
        if (collection != null && !collection.isEmpty()) {
            Cursor<T> f10 = f();
            try {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    f10.put(it.next());
                }
                b(f10);
            } finally {
                k(f10);
            }
        }
    }

    public final QueryBuilder<T> i() {
        BoxStore boxStore = this.f17323a;
        return new QueryBuilder<>(this, boxStore.f17302b, (String) boxStore.f17303c.get(this.f17324b));
    }

    public final void j(Cursor<T> cursor) {
        if (this.f17325c.get() == null) {
            Transaction tx = cursor.getTx();
            if (!tx.f17322e) {
                tx.a();
                if (!tx.nativeIsRecycled(tx.f17318a) && tx.f17320c) {
                    tx.a();
                    tx.nativeRecycle(tx.f17318a);
                    return;
                }
            }
            throw new IllegalStateException("Illegal reader TX state");
        }
    }

    public final void k(Cursor<T> cursor) {
        if (this.f17325c.get() == null) {
            Transaction tx = cursor.getTx();
            if (!tx.f17322e) {
                cursor.close();
                tx.a();
                tx.nativeAbort(tx.f17318a);
                tx.close();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Cursor f10 = f();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                f10.deleteEntity(f10.getId(it.next()));
            }
            b(f10);
        } finally {
            k(f10);
        }
    }

    public final void m() {
        Cursor<T> f10 = f();
        try {
            f10.deleteAll();
            b(f10);
        } finally {
            k(f10);
        }
    }
}
