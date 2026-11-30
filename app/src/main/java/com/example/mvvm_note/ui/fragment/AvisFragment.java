package com.example.mvvm_note.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.mvvm_note.R;
import com.example.mvvm_note.data.model.AirPollution;
import com.example.mvvm_note.data.model.Weather;
import com.example.mvvm_note.databinding.FragmentAvisBinding;
import com.example.mvvm_note.domain.AvisSeance;
import com.example.mvvm_note.viewmodel.MeteoViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AvisFragment extends Fragment {

    private FragmentAvisBinding binding;
    private MeteoViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentAvisBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(MeteoViewModel.class);

        updateAvis();

        viewModel.getMeteo().observe(getViewLifecycleOwner(), weather -> updateAvis());
        viewModel.getAirPollution().observe(getViewLifecycleOwner(), air -> updateAvis());

        viewModel.getErreur().observe(getViewLifecycleOwner(), msg -> {
            binding.textErreur.setText(msg);
            binding.textErreur.setVisibility(msg == null ? View.GONE : View.VISIBLE);
        });
    }

    private void updateAvis() {
        Weather meteo = viewModel.getMeteo().getValue();
        AirPollution air = viewModel.getAirPollution().getValue();

        if (meteo == null || meteo.getMain() == null || air == null) {
            binding.textSeanceTerre.setText(R.string.meteo_pas_chargee);
            binding.textSeanceEau.setText("");
            return;
        }

        double temp = meteo.getMain().getTemperature();
        int aqi = air.getAqi();

        boolean terre = AvisSeance.terreMaintenue(aqi, temp);
        boolean eau = AvisSeance.eauMaintenue(aqi, temp);

        String statutTerre = getString(terre ? R.string.maintenue : R.string.annulee);
        String statutEau = getString(eau ? R.string.maintenue : R.string.annulee);

        binding.textSeanceTerre.setText(getString(R.string.format_seance_terre, statutTerre));
        binding.textSeanceEau.setText(getString(R.string.format_seance_eau, statutEau));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
