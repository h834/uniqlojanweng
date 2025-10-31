package n4;

import aj.t;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n4.i;
import p.b;
import zr.d0;
import zr.n0;

/* compiled from: InvalidationTracker.kt */
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f24020a;

    public j(i iVar) {
        this.f24020a = iVar;
    }

    public final as.h a() {
        i iVar = this.f24020a;
        as.h hVar = new as.h();
        Cursor l10 = iVar.f23999a.l(new r4.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null);
        while (l10.moveToNext()) {
            try {
                hVar.add(Integer.valueOf(l10.getInt(0)));
            } finally {
            }
        }
        Unit unit = Unit.f21786a;
        t.F(l10, null);
        as.h a10 = n0.a(hVar);
        if (!a10.isEmpty()) {
            if (this.f24020a.h != null) {
                r4.f fVar = this.f24020a.h;
                if (fVar != null) {
                    fVar.r();
                } else {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        return a10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set<Integer> set;
        ReentrantReadWriteLock.ReadLock readLock = this.f24020a.f23999a.h.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readWriteLock.readLock()");
        readLock.lock();
        try {
            try {
            } finally {
                readLock.unlock();
                this.f24020a.getClass();
            }
        } catch (SQLiteException e10) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
            set = d0.f39238a;
        } catch (IllegalStateException e11) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
            set = d0.f39238a;
        }
        if (this.f24020a.b() && this.f24020a.f24004f.compareAndSet(true, false) && !this.f24020a.f23999a.g().S().k0()) {
            r4.b S = this.f24020a.f23999a.g().S();
            S.O();
            try {
                set = a();
                S.K();
                S.X();
                readLock.unlock();
                this.f24020a.getClass();
                if (!set.isEmpty()) {
                    i iVar = this.f24020a;
                    synchronized (iVar.f24007j) {
                        Iterator<Map.Entry<i.c, i.d>> it = iVar.f24007j.iterator();
                        while (true) {
                            b.e eVar = (b.e) it;
                            if (eVar.hasNext()) {
                                ((i.d) ((Map.Entry) eVar.next()).getValue()).a(set);
                            } else {
                                Unit unit = Unit.f21786a;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                S.X();
                throw th2;
            }
        }
    }
}
