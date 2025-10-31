package i1;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import h1.r;
import java.util.List;

/* compiled from: ObservableListAdapter.java */
/* loaded from: classes.dex */
public final class g<T> extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public List<T> f16750a;

    /* renamed from: b, reason: collision with root package name */
    public a f16751b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f16752c;

    /* renamed from: i, reason: collision with root package name */
    public final LayoutInflater f16756i;

    /* renamed from: e, reason: collision with root package name */
    public final int f16754e = R.layout.simple_spinner_item;

    /* renamed from: d, reason: collision with root package name */
    public final int f16753d = R.layout.simple_spinner_dropdown_item;

    /* renamed from: f, reason: collision with root package name */
    public final int f16755f = 0;

    /* compiled from: ObservableListAdapter.java */
    /* loaded from: classes.dex */
    public class a extends r.a {
        public a() {
        }

        @Override // h1.r.a
        public final void a(r rVar) {
            g.this.notifyDataSetChanged();
        }

        @Override // h1.r.a
        public final void e(r rVar) {
            g.this.notifyDataSetChanged();
        }

        @Override // h1.r.a
        public final void f(r rVar) {
            g.this.notifyDataSetChanged();
        }

        @Override // h1.r.a
        public final void g(r rVar) {
            g.this.notifyDataSetChanged();
        }

        @Override // h1.r.a
        public final void h(r rVar) {
            g.this.notifyDataSetChanged();
        }
    }

    public g(Context context, List list) {
        this.f16752c = context;
        this.f16756i = (LayoutInflater) context.getSystemService("layout_inflater");
        c(list);
    }

    public final View b(int i10, int i11, View view, ViewGroup viewGroup) {
        View findViewById;
        CharSequence valueOf;
        if (view == null) {
            if (i10 == 0) {
                view = new TextView(this.f16752c);
            } else {
                view = this.f16756i.inflate(i10, viewGroup, false);
            }
        }
        int i12 = this.f16755f;
        if (i12 == 0) {
            findViewById = view;
        } else {
            findViewById = view.findViewById(i12);
        }
        TextView textView = (TextView) findViewById;
        T t7 = this.f16750a.get(i11);
        if (t7 instanceof CharSequence) {
            valueOf = (CharSequence) t7;
        } else {
            valueOf = String.valueOf(t7);
        }
        textView.setText(valueOf);
        return view;
    }

    public final void c(List<T> list) {
        List<T> list2 = this.f16750a;
        if (list2 == list) {
            return;
        }
        if (list2 instanceof r) {
            ((r) list2).I(this.f16751b);
        }
        this.f16750a = list;
        if (list instanceof r) {
            if (this.f16751b == null) {
                this.f16751b = new a();
            }
            ((r) this.f16750a).u(this.f16751b);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f16750a.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        return b(this.f16753d, i10, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        return this.f16750a.get(i10);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        return b(this.f16754e, i10, view, viewGroup);
    }
}
