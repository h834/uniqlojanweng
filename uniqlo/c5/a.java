package c5;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* compiled from: PagerAdapter.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final DataSetObservable f7140a = new DataSetObservable();

    /* renamed from: b, reason: collision with root package name */
    public DataSetObserver f7141b;

    public abstract void a(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj);

    public abstract int c();

    public int d(@NonNull Object obj) {
        return -1;
    }

    public CharSequence e(int i10) {
        return null;
    }

    @NonNull
    public abstract Object f(@NonNull ViewGroup viewGroup, int i10);

    public abstract boolean g(@NonNull View view, @NonNull Object obj);

    public final void h() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f7141b;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f7140a.notifyChanged();
    }

    public Parcelable j() {
        return null;
    }

    public void b() {
    }

    public void l(@NonNull ViewGroup viewGroup) {
    }

    public void i(Parcelable parcelable, ClassLoader classLoader) {
    }

    public void k(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
    }
}
