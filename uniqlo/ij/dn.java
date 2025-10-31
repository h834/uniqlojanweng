package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: FragmentNotificationSettingBindingImpl.java */
/* loaded from: classes2.dex */
public final class dn extends cn {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 1);
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.notification_permission_layout, 3);
        sparseIntArray.put(R.id.notification_permission_title, 4);
        sparseIntArray.put(R.id.notification_permission_desc, 5);
        sparseIntArray.put(R.id.user_guidance_image_layout, 6);
        sparseIntArray.put(R.id.user_guidance_image_header, 7);
        sparseIntArray.put(R.id.tap_on_notification, 8);
        sparseIntArray.put(R.id.play_icon, 9);
        sparseIntArray.put(R.id.toggle_switch, 10);
        sparseIntArray.put(R.id.allow_notification, 11);
        sparseIntArray.put(R.id.notification_permission_button, 12);
        sparseIntArray.put(R.id.shadowView, 13);
        sparseIntArray.put(R.id.recycler_view, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dn(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 15, null, I);
        Button button = (Button) b02[12];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[3];
        RecyclerView recyclerView = (RecyclerView) b02[14];
        Toolbar toolbar = (Toolbar) b02[2];
        this.H = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.H = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
