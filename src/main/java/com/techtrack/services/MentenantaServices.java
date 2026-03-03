package com.techtrack.services;

import com.techtrack.dtos.MentenantaRequest;
import com.techtrack.entity.Echipament;
import com.techtrack.entity.Mentenanta;
import com.techtrack.entity.Status;
import com.techtrack.exception.EchipamentNotFoundException;
import com.techtrack.exception.MentenantaNotFoundException;
import com.techtrack.exception.MentenantaStatusNotFoundException;
import com.techtrack.mapper.MentenantaMapper;
import com.techtrack.repository.EchipamentRepository;
import com.techtrack.repository.MentenantaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MentenantaServices {
    private final MentenantaRepository mentenantaRepository;
    private final EchipamentRepository echipamentRepository;

    @Transactional
    public Mentenanta createMentenanta(MentenantaRequest request)
    {
        Mentenanta mentenanta = MentenantaMapper.toEntity(request);
        Echipament echipament = echipamentRepository
                .findById(request.getEchipamentId())
                .orElseThrow(EchipamentNotFoundException::new);
        mentenanta.setEchipament(echipament);
        return mentenantaRepository.save(mentenanta);
    }

    @Transactional
    public Mentenanta updateMentenanta(MentenantaRequest request, Long id)
    {
        Mentenanta mentenanta = mentenantaRepository
                .findById(id).orElseThrow(
                MentenantaNotFoundException::new);
        Echipament echipament = echipamentRepository
                .findById(request.getEchipamentId())
                .orElseThrow(EchipamentNotFoundException::new);
        mentenanta.setEchipament(echipament);
        mentenanta.setDescriereProblema(request.getDescriereProblema());
        mentenanta.setCost(request.getCost());
        mentenanta.setStatus(request.getStatus());
        mentenanta.setDataRevenire(request.getDataRevenire());
        mentenanta.setDataTrimitere(request.getDataTrimitere());
        return mentenantaRepository.save(mentenanta);

    }

    public Mentenanta getMentenanta(Long id) {
        return mentenantaRepository.findById(id).orElseThrow(
                MentenantaNotFoundException::new);
    }

    @Transactional
    public void deleteMentenanta(Long id) {
        Mentenanta mentenanta = mentenantaRepository
                .findById(id)
                .orElseThrow(MentenantaNotFoundException::new);
        mentenantaRepository.delete(mentenanta);
    }

    public List<Mentenanta> findByStatus(Status status) {
        List<Mentenanta> mententanta = mentenantaRepository
                .findByStatus(status);
        if (mententanta.isEmpty()) {
            throw new MentenantaStatusNotFoundException();
        }
        return mententanta;
    }
}
