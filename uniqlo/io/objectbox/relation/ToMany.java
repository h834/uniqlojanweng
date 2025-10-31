package io.objectbox.relation;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.exception.DbDetachedException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import vp.e;
import yp.a;
import yp.b;

/* loaded from: classes2.dex */
public class ToMany<TARGET> implements List<TARGET>, Serializable {

    /* renamed from: t, reason: collision with root package name */
    public static final Integer f17422t = 1;

    /* renamed from: a, reason: collision with root package name */
    public final Object f17423a;

    /* renamed from: b, reason: collision with root package name */
    public final b<Object, TARGET> f17424b;

    /* renamed from: c, reason: collision with root package name */
    public volatile a f17425c;

    /* renamed from: d, reason: collision with root package name */
    public List<TARGET> f17426d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f17427e;

    /* renamed from: f, reason: collision with root package name */
    public volatile LinkedHashMap f17428f;

    /* renamed from: i, reason: collision with root package name */
    public LinkedHashMap f17429i;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f17430p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f17431q;

    /* renamed from: r, reason: collision with root package name */
    public transient BoxStore f17432r;

    /* renamed from: s, reason: collision with root package name */
    public volatile transient io.objectbox.a<TARGET> f17433s;

    public ToMany(Object obj, b<?, TARGET> bVar) {
        if (obj != null) {
            if (bVar != null) {
                this.f17423a = obj;
                this.f17424b = bVar;
                return;
            }
            throw new IllegalArgumentException("No relation info given (null)");
        }
        throw new IllegalArgumentException("No source entity given (null)");
    }

    public final void a() {
        io.objectbox.a<TARGET> aVar;
        List<TARGET> list;
        if (this.f17426d == null) {
            long id2 = this.f17424b.f37726a.getIdGetter().getId(this.f17423a);
            if (id2 == 0) {
                synchronized (this) {
                    if (this.f17426d == null) {
                        if (this.f17425c == null) {
                            synchronized (this) {
                                if (this.f17425c == null) {
                                    this.f17425c = new a();
                                }
                            }
                        }
                        this.f17426d = new CopyOnWriteArrayList();
                    }
                }
                return;
            }
            if (this.f17433s == null) {
                try {
                    BoxStore boxStore = (BoxStore) e.f33629b.a(this.f17423a.getClass(), "__boxStore").get(this.f17423a);
                    this.f17432r = boxStore;
                    if (boxStore != null) {
                        boxStore.C(this.f17424b.f37726a.getEntityClass());
                        this.f17433s = this.f17432r.C(this.f17424b.f37727b.getEntityClass());
                    } else {
                        throw new DbDetachedException("Cannot resolve relation for detached entities, call box.attach(entity) beforehand.");
                    }
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                }
            }
            this.f17424b.getClass();
            if (this.f17424b.f37728c != null) {
                aVar = this.f17433s;
                try {
                    list = aVar.e().getBacklinkEntities(this.f17424b.f37727b.getEntityId(), this.f17424b.f37728c, id2);
                } finally {
                }
            } else {
                aVar = this.f17433s;
                int entityId = this.f17424b.f37727b.getEntityId();
                this.f17424b.getClass();
                Cursor<TARGET> e11 = aVar.e();
                try {
                    List<TARGET> relationEntities = e11.getRelationEntities(entityId, 0, id2, true);
                    aVar.j(e11);
                    list = relationEntities;
                } finally {
                }
            }
            synchronized (this) {
                if (this.f17426d == null) {
                    this.f17426d = list;
                }
            }
        }
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean add(TARGET target) {
        j(target);
        return this.f17426d.add(target);
    }

    @Override // java.util.List
    public final synchronized boolean addAll(int i10, Collection<? extends TARGET> collection) {
        h();
        Iterator<? extends TARGET> it = collection.iterator();
        while (it.hasNext()) {
            j(it.next());
        }
        return this.f17426d.addAll(i10, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized void clear() {
        h();
        List<TARGET> list = this.f17426d;
        if (list != null) {
            Iterator<TARGET> it = list.iterator();
            while (it.hasNext()) {
                this.f17429i.put(it.next(), Boolean.TRUE);
            }
            list.clear();
        }
        LinkedHashMap linkedHashMap = this.f17428f;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
        HashMap hashMap = this.f17427e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        a();
        return this.f17426d.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        a();
        return this.f17426d.containsAll(collection);
    }

    @Override // java.util.List
    public final TARGET get(int i10) {
        a();
        return this.f17426d.get(i10);
    }

    public final void h() {
        a();
        if (this.f17428f == null) {
            synchronized (this) {
                if (this.f17428f == null) {
                    this.f17428f = new LinkedHashMap();
                    this.f17429i = new LinkedHashMap();
                    this.f17427e = new HashMap();
                    for (TARGET target : this.f17426d) {
                        Integer num = (Integer) this.f17427e.put(target, f17422t);
                        if (num != null) {
                            this.f17427e.put(target, Integer.valueOf(num.intValue() + 1));
                        }
                    }
                }
            }
        }
    }

    public final void i(Cursor cursor) {
        Object[] objArr;
        Object[] array;
        this.f17424b.getClass();
        vp.b<TARGET> idGetter = this.f17424b.f37727b.getIdGetter();
        synchronized (this) {
            objArr = null;
            if (this.f17431q.isEmpty()) {
                array = null;
            } else {
                array = this.f17431q.toArray();
            }
            this.f17431q.clear();
            if (!this.f17430p.isEmpty()) {
                objArr = this.f17430p.toArray();
            }
            this.f17430p.clear();
        }
        if (array != null) {
            for (Object obj : array) {
                long id2 = idGetter.getId(obj);
                if (id2 != 0) {
                    cursor.deleteEntity(id2);
                }
            }
        }
        if (objArr != null) {
            for (Object obj2 : objArr) {
                cursor.put(obj2);
            }
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        return this.f17426d.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        a();
        return this.f17426d.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<TARGET> iterator() {
        a();
        return this.f17426d.iterator();
    }

    public final void j(TARGET target) {
        h();
        Integer num = (Integer) this.f17427e.put(target, f17422t);
        if (num != null) {
            this.f17427e.put(target, Integer.valueOf(num.intValue() + 1));
        }
        this.f17428f.put(target, Boolean.TRUE);
        this.f17429i.remove(target);
    }

    public final void l(TARGET target) {
        h();
        Integer num = (Integer) this.f17427e.remove(target);
        if (num != null) {
            if (num.intValue() == 1) {
                this.f17427e.remove(target);
                this.f17428f.remove(target);
                this.f17429i.put(target, Boolean.TRUE);
            } else if (num.intValue() > 1) {
                this.f17427e.put(target, Integer.valueOf(num.intValue() - 1));
            } else {
                throw new IllegalStateException("Illegal count: " + num);
            }
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        return this.f17426d.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator<TARGET> listIterator() {
        a();
        return this.f17426d.listIterator();
    }

    @Override // java.util.List
    public final synchronized TARGET remove(int i10) {
        TARGET remove;
        h();
        remove = this.f17426d.remove(i10);
        l(remove);
        return remove;
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean removeAll(Collection<?> collection) {
        boolean z10;
        Iterator<?> it = collection.iterator();
        z10 = false;
        while (it.hasNext()) {
            z10 |= remove(it.next());
        }
        return z10;
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean retainAll(Collection<?> collection) {
        boolean z10;
        h();
        z10 = false;
        ArrayList arrayList = null;
        for (TARGET target : this.f17426d) {
            if (!collection.contains(target)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(target);
                z10 = true;
            }
        }
        if (arrayList != null) {
            removeAll(arrayList);
        }
        return z10;
    }

    @Override // java.util.List
    public final synchronized TARGET set(int i10, TARGET target) {
        TARGET target2;
        h();
        target2 = this.f17426d.set(i10, target);
        l(target2);
        j(target);
        return target2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        a();
        return this.f17426d.size();
    }

    @Override // java.util.List
    public final List<TARGET> subList(int i10, int i11) {
        a();
        return this.f17426d.subList(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        a();
        return this.f17426d.toArray();
    }

    @Override // java.util.List
    public final synchronized void add(int i10, TARGET target) {
        j(target);
        this.f17426d.add(i10, target);
    }

    @Override // java.util.List
    public final ListIterator<TARGET> listIterator(int i10) {
        a();
        return this.f17426d.listIterator(i10);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        a();
        return (T[]) this.f17426d.toArray(tArr);
    }

    @Override // java.util.List, java.util.Collection
    public final synchronized boolean addAll(Collection<? extends TARGET> collection) {
        h();
        Iterator<? extends TARGET> it = collection.iterator();
        while (it.hasNext()) {
            j(it.next());
        }
        return this.f17426d.addAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.Collection
    public final synchronized boolean remove(Object obj) {
        boolean remove;
        h();
        remove = this.f17426d.remove(obj);
        if (remove) {
            l(obj);
        }
        return remove;
    }
}
