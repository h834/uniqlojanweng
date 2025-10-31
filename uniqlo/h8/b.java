package h8;

import android.location.Location;
import android.util.Log;
import com.google.android.gms.location.LocationResult;
import hr.h;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb.i;
import wq.k;

/* compiled from: LocationDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b extends i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f15619a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f15620b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k<Pair<Double, Double>> f15621c;

    public b(d dVar, long j10, h.a aVar) {
        this.f15619a = dVar;
        this.f15620b = j10;
        this.f15621c = aVar;
    }

    @Override // vb.i
    public final void onLocationResult(@NotNull LocationResult locationResult) {
        Location location;
        double d5;
        Intrinsics.checkNotNullParameter(locationResult, "locationResult");
        Log.i("LocationDataManagerImpl", "Executed location update.");
        List list = locationResult.f8893a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        double d10 = 0.0d;
        if (location != null) {
            d5 = location.getLatitude();
        } else {
            d5 = 0.0d;
        }
        Double valueOf = Double.valueOf(d5);
        if (location != null) {
            d10 = location.getLongitude();
        }
        Pair<Double, Double> pair = new Pair<>(valueOf, Double.valueOf(d10));
        d dVar = this.f15619a;
        dVar.f15630g = pair;
        dVar.f15629f = this.f15620b;
        ((h.a) this.f15621c).b(pair);
    }
}
