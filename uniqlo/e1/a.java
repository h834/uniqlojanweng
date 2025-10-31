package e1;

import ag.x;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import e1.b;

/* compiled from: CursorAdapter.java */
/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: i, reason: collision with root package name */
    public e1.b f12392i;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12387b = true;

    /* renamed from: c, reason: collision with root package name */
    public Cursor f12388c = null;

    /* renamed from: a, reason: collision with root package name */
    public boolean f12386a = false;

    /* renamed from: d, reason: collision with root package name */
    public int f12389d = -1;

    /* renamed from: e, reason: collision with root package name */
    public C0170a f12390e = new C0170a();

    /* renamed from: f, reason: collision with root package name */
    public b f12391f = new b();

    /* compiled from: CursorAdapter.java */
    /* renamed from: e1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0170a extends ContentObserver {
        public C0170a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            Cursor cursor;
            a aVar = a.this;
            if (aVar.f12387b && (cursor = aVar.f12388c) != null && !cursor.isClosed()) {
                aVar.f12386a = aVar.f12388c.requery();
            }
        }
    }

    /* compiled from: CursorAdapter.java */
    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            a aVar = a.this;
            aVar.f12386a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            a aVar = a.this;
            aVar.f12386a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context) {
    }

    public abstract void b(View view, Cursor cursor);

    public void c(Cursor cursor) {
        Cursor cursor2 = this.f12388c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0170a c0170a = this.f12390e;
                if (c0170a != null) {
                    cursor2.unregisterContentObserver(c0170a);
                }
                b bVar = this.f12391f;
                if (bVar != null) {
                    cursor2.unregisterDataSetObserver(bVar);
                }
            }
            this.f12388c = cursor;
            if (cursor != null) {
                C0170a c0170a2 = this.f12390e;
                if (c0170a2 != null) {
                    cursor.registerContentObserver(c0170a2);
                }
                b bVar2 = this.f12391f;
                if (bVar2 != null) {
                    cursor.registerDataSetObserver(bVar2);
                }
                this.f12389d = cursor.getColumnIndexOrThrow("_id");
                this.f12386a = true;
                notifyDataSetChanged();
            } else {
                this.f12389d = -1;
                this.f12386a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String d(Cursor cursor);

    public abstract View e(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (this.f12386a && (cursor = this.f12388c) != null) {
            return cursor.getCount();
        }
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (this.f12386a) {
            this.f12388c.moveToPosition(i10);
            if (view == null) {
                c cVar = (c) this;
                view = cVar.f12398r.inflate(cVar.f12397q, viewGroup, false);
            }
            b(view, this.f12388c);
            return view;
        }
        return null;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f12392i == null) {
            this.f12392i = new e1.b(this);
        }
        return this.f12392i;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        Cursor cursor;
        if (this.f12386a && (cursor = this.f12388c) != null) {
            cursor.moveToPosition(i10);
            return this.f12388c;
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        Cursor cursor;
        if (!this.f12386a || (cursor = this.f12388c) == null || !cursor.moveToPosition(i10)) {
            return 0L;
        }
        return this.f12388c.getLong(this.f12389d);
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (this.f12386a) {
            if (this.f12388c.moveToPosition(i10)) {
                if (view == null) {
                    view = e(viewGroup);
                }
                b(view, this.f12388c);
                return view;
            }
            throw new IllegalStateException(x.f("couldn't move cursor to position ", i10));
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }
}
