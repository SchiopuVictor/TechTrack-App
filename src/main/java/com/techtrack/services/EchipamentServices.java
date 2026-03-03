package com.techtrack.services;

import com.techtrack.dtos.EchipamentRequest;
import com.techtrack.entity.Echipament;
import com.techtrack.dtos.EchipamentResponse;
import com.techtrack.entity.Angajat;
import com.techtrack.entity.Echipament;
import com.techtrack.entity.Locatie;
import com.techtrack.entity.Stare;
import com.techtrack.exception.*;
import com.techtrack.mapper.EchipamentMapper;
import com.techtrack.repository.AngajatRepository;
import com.techtrack.repository.EchipamentRepository;
import com.techtrack.repository.LocatieRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EchipamentServices {
    private final EchipamentRepository echipamentRepository;
    private final LocatieRepository locatieRepository;
    private final AngajatRepository angajatRepository;

    @Transactional
    public Echipament createEchipament(EchipamentRequest request)
    {
        Locatie locatie = locatieRepository
                .findById(request.getLocatieId())
                .orElseThrow(LocationNotFoundException::new);
        Angajat angajat = angajatRepository
                .findById(request.getAngajat_responsabil_id())
                .orElseThrow(AngajatNotFoundException::new);
        Echipament echipament = EchipamentMapper.toEntity(request);
        echipament.setAngajatResponsabil(angajat);
        echipament.setLocatie(locatie);
        return echipamentRepository.save(echipament);

    }

    public List<Echipament> finByModel(String model)
    {
        List<Echipament> echipament = echipamentRepository
                .findByModel(model);

        if (echipament.isEmpty())
        {
            throw new EchipamentModelNotFoundException();
        }
        return echipament;
    }

    public List<Echipament>findByStare(Stare stare)
    {
        List<Echipament> echipament = echipamentRepository
                .findByStare(stare);

        if (echipament.isEmpty())
        {
            throw new EchipamentStareNotFoundException();
        }

        return echipament;
    }

    public List<Echipament> findByTip(String tip)
    {
        List<Echipament> echipament = echipamentRepository
                .findByTip(tip);

        if (echipament.isEmpty())
        {
            throw new EchipamentTipNotFoundException();
        }

        return echipament;
    }

    @Transactional
    public Echipament updateEchipament(EchipamentRequest request, Long id)
    {
        Echipament echipament = echipamentRepository
                .findById(id)
                .orElseThrow(EchipamentNotFoundException::new);
        Angajat angajat = angajatRepository
                .findById(request.getAngajat_responsabil_id())
                .orElseThrow(AngajatNotFoundException::new);
        Locatie locatie = locatieRepository
                .findById(request.getLocatieId())
                .orElseThrow(LocationNotFoundException::new);

        echipament.setAngajatResponsabil(angajat);
        echipament.setLocatie(locatie);
        echipament.setDenumire(request.getDenumire());
        echipament.setModel(request.getModel());
        echipament.setTip(request.getTip());
        echipament.setDataAchizitie(request.getDataAchizitie());
        echipament.setValoare(request.getValoare());
        echipament.setStare(request.getStare());
        return echipamentRepository.save(echipament);
    }

    @Transactional
    public void deleteEchipament(Long id)
    {
        Echipament echipament = echipamentRepository
                .findById(id)
                .orElseThrow(EchipamentNotFoundException::new);
        echipamentRepository.delete(echipament);
    }

    public Echipament getEchipament(Long id)
    {
        return echipamentRepository.findById(id)
                .orElseThrow(EchipamentNotFoundException::new);
    }

}
