package io.objectbox.relation;

import io.objectbox.Cursor;
import java.io.Serializable;
import java.lang.reflect.Field;
import vp.e;
import yp.b;

/* loaded from: classes2.dex */
public class ToOne<TARGET> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17434a;

    /* renamed from: b, reason: collision with root package name */
    public final b<Object, TARGET> f17435b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f17436c;

    /* renamed from: d, reason: collision with root package name */
    public transient Field f17437d;

    /* renamed from: e, reason: collision with root package name */
    public TARGET f17438e;

    /* renamed from: f, reason: collision with root package name */
    public long f17439f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17440i;

    public ToOne(Object obj, b<?, TARGET> bVar) {
        if (obj != null) {
            if (bVar != null) {
                this.f17434a = obj;
                this.f17435b = bVar;
                this.f17436c = bVar.f37728c.f17370d;
                return;
            }
            throw new IllegalArgumentException("No relation info given (null)");
        }
        throw new IllegalArgumentException("No source entity given (null)");
    }

    public final long a() {
        if (this.f17436c) {
            return this.f17439f;
        }
        Field field = this.f17437d;
        Object obj = this.f17434a;
        if (field == null) {
            this.f17437d = e.f33629b.a(obj.getClass(), this.f17435b.f37728c.f17369c);
        }
        Field field2 = this.f17437d;
        try {
            Long l10 = (Long) field2.get(obj);
            if (l10 != null) {
                return l10.longValue();
            }
            return 0L;
        } catch (IllegalAccessException unused) {
            throw new RuntimeException("Could not access field " + field2);
        }
    }

    public final void b(Cursor<TARGET> cursor) {
        this.f17440i = false;
        setTargetId(cursor.put(this.f17438e));
        TARGET target = this.f17438e;
        synchronized (this) {
            this.f17438e = target;
        }
    }

    public final void c(TARGET target) {
        boolean z10;
        if (target != null) {
            long id2 = this.f17435b.f37727b.getIdGetter().getId(target);
            if (id2 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f17440i = z10;
            setTargetId(id2);
            synchronized (this) {
                this.f17438e = target;
            }
            return;
        }
        setTargetId(0L);
        synchronized (this) {
            this.f17438e = null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ToOne)) {
            return false;
        }
        ToOne toOne = (ToOne) obj;
        if (this.f17435b != toOne.f17435b || a() != toOne.a()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long a10 = a();
        return (int) (a10 ^ (a10 >>> 32));
    }

    public void setTargetId(long j10) {
        if (this.f17436c) {
            this.f17439f = j10;
        } else {
            try {
                Field field = this.f17437d;
                Object obj = this.f17434a;
                if (field == null) {
                    this.f17437d = e.f33629b.a(obj.getClass(), this.f17435b.f37728c.f17369c);
                }
                this.f17437d.set(obj, Long.valueOf(j10));
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Could not update to-one ID in entity", e10);
            }
        }
        if (j10 != 0) {
            this.f17440i = false;
        }
    }
}
